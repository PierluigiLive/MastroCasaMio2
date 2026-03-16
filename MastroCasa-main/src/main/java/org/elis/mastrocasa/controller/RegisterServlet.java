package org.elis.mastrocasa.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.nio.channels.AlreadyBoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.CittaDao;
import org.elis.mastrocasa.dao.definition.DaoFactory;
import org.elis.mastrocasa.dao.definition.PreferitiDao;
import org.elis.mastrocasa.dao.definition.ProfessioneDao;
import org.elis.mastrocasa.dao.definition.ProfessioneUtenteDao;
import org.elis.mastrocasa.dao.definition.RecensioneDao;
import org.elis.mastrocasa.dao.definition.UtenteDao;
import org.elis.mastrocasa.dao.definition.VeicoloDao;
import org.elis.mastrocasa.dao.exception.AlreadyExistsException;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.dao.exception.FormatException;
import org.elis.mastrocasa.dao.exception.RegisterFormatException;
import org.elis.mastrocasa.dao.jdbc.JdbcProfessioneDao;
import org.elis.mastrocasa.dao.jdbc.JdbcProfessioneUtenteDao;
import org.elis.mastrocasa.dao.jdbc.JdbcUtenteDao;
import org.elis.mastrocasa.enums.RegisterFormatError;
import org.elis.mastrocasa.enums.ErrorType;
import org.elis.mastrocasa.enums.Genere;
import org.elis.mastrocasa.enums.Utenza;
import org.elis.mastrocasa.model.Citta;
import org.elis.mastrocasa.model.Professione;
import org.elis.mastrocasa.model.Utente;
import org.elis.mastrocasa.utility.DataSourceConfig;
import org.elis.mastrocasa.utility.PasswordUtil;



@WebServlet("/registrazione")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private UtenteDao  utenteDao;
	private ProfessioneUtenteDao  professioneUtenteDao;
	private ProfessioneDao professioneDao;
	private CittaDao   cittaDao;

	@Override
	public void init() throws ServletException {
		
		this.cittaDao  = DaoFactory.getInstance().getCittaDao();
		this.utenteDao = DaoFactory.getInstance().getUtenteDao();
		this.professioneDao  = DaoFactory.getInstance().getProfessioneDao();
		this.professioneUtenteDao  = DaoFactory.getInstance().getProfessioneUtenteDao();
		super.init();
	}


	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {


		if( request.getSession().getAttribute("user") == null ) {
			try {
				request.setAttribute("listaProfessioni", professioneDao.findWholeProfessioniTree());
				request.setAttribute("listaCitta", cittaDao.findAll());
				request.setAttribute("listaGeneri", Genere.values());
			}
			catch (DatabaseAccessException e) {

			    request.setAttribute("error", ErrorType.DATABASE_ACCESS_EXCEPTION);
			    
			    e.printStackTrace(); 

			    request.getRequestDispatcher("/WEB-INF/errorPages/databaseError.jsp")
			           .forward(request, response);
			    return;
			}
			catch (Exception e) {
				e.printStackTrace();
			}
			
			request.getRequestDispatcher("/public_jsp/Registrazione.jsp").forward(request, response);			
		}
		else {
			response.sendRedirect(request.getContextPath());
		}
		
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String nome = request.getParameter("nome");
		String cognome = request.getParameter("cognome");
		String dataNascita = request.getParameter("data_nascita");
		String cf = request.getParameter("cf");
		String telefono = request.getParameter("telefono");
		String sesso = request.getParameter("sesso");
		String citta = request.getParameter("citta");
		String utenzaStr = request.getParameter("utenza");

		RegisterFormatException formatException = null;
		try {
			formatException = checkRegisterFormat(email, password, nome, cognome, dataNascita, cf, telefono, citta, sesso);

			if(formatException.hasErrors()) {
				throw formatException;
			}

			Utente utente = new Utente();

			utente.setEmail(email);
			utente.setPassword(PasswordUtil.hashPassword(password));
			utente.setNome(nome);
			utente.setCognome(cognome);
			utente.setDataDiNascita(LocalDate.parse(dataNascita));
			utente.setCf(cf);
			utente.setTelefono(telefono);
			utente.setGenere(Genere.fromInt(Integer.parseInt(sesso)));
			utente.setId_citta(Integer.parseInt(citta));
			
			Utenza utenza = Utenza.fromInt(Integer.parseInt(utenzaStr));
			utente.setUtenza(Utenza.fromInt(Integer.parseInt(utenzaStr)));


			Long id = utenteDao.insertUser(utente);
			

			utente.setId(id);

			if( utenza == Utenza.PROFESSIONISTA ){
				
				String[] professioniId = request.getParameterValues("professione");

				insertProfessioneUtente(utente, professioniId);

				for( String professione : professioniId ) {
					utente.aggiungiProfessione(new Professione(Integer.parseInt(professione)));;
				}
			}

			HttpSession session = request.getSession();
			session.setAttribute("user", utente);
			if( utente.getUtenza() == Utenza.UTENTE ) {
				response.sendRedirect(request.getContextPath());
			}
			else if( utente.getUtenza() == Utenza.PROFESSIONISTA ) {
				response.sendRedirect(request.getContextPath()+"/tasker");
			}
			return;
		}
		catch (RegisterFormatException e) {
			e.printStackTrace(); 
			request.setAttribute("formatErrors", formatException.getErrors());
			doGet(request, response);
			return;
		}catch (AlreadyExistsException e) {
			e.printStackTrace(); 
			request.setAttribute("error", new ArrayList<ErrorType>(List.of(ErrorType.ALREADY_EXISTS_EXCEPTION)));
			doGet(request, response);
			return;
		}catch (DatabaseAccessException e) {
		    e.printStackTrace(); 

		    request.getRequestDispatcher("/WEB-INF/errorPages/databaseError.jsp")
		           .forward(request, response);
		    return;
		}catch (FormatException e) {
			e.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	private boolean passwordCheck(String password) {

		if(password == null || password.length() < 8) {
			return false;
		}

		int maiuscoleCounter = 0;
		int minuscoleCounter = 0;
		int simboliCounter = 0;
		int numeriCounter = 0;

		for(char c : password.toCharArray()) {

			if(Character.MIN_VALUE == c || Character.isWhitespace(c)) {
				return false;
			}

			if(Character.isUpperCase(c)) {
				maiuscoleCounter++;
			}
			else if(Character.isLowerCase(c)) {
				minuscoleCounter++;
			}
			else if(Character.isDigit(c)) {
				numeriCounter++;
			}
			else {
				simboliCounter++;
			}
		}


		return maiuscoleCounter > 0 &&
				minuscoleCounter > 0 &&
				simboliCounter > 0 &&
				numeriCounter > 0;
	}

	private RegisterFormatException checkRegisterFormat (String email, String password, String nome, String cognome, String dataNascita,
			String cf, String telefono, String citta, String sesso) throws Exception{

		RegisterFormatException formatException = new RegisterFormatException();


		if (nome == null || nome.isBlank()) {
			formatException.setNomeNonValido();
		}

		if (cognome == null || cognome.isBlank()) {
			formatException.setCognomeNonValido();
		}


		if(email == null || email.isBlank() || email.length() < 5 || !email.contains("@") || !email.contains(".")) {
			formatException.setEmailNonValida();
		}


		if(!passwordCheck(password)){
			formatException.setPasswordNonValida();
		}

		if(telefono == null || telefono.length() != 10) {
			formatException.setTelefonoNonValido();
		} else {
			for(char c : telefono.toCharArray()) {
				if(!Character.isDigit(c)) {
					formatException.setTelefonoNonValido();
					break;
				}
			}
		}


		if(cf == null || cf.length() != 16) {
			formatException.setCfNonValido();
		} else {
			for(char c : cf.toCharArray()) {
				if(!Character.isLetterOrDigit(c)) {
					formatException.setCfNonValido();
					break;
				}
			}
		}

		LocalDate data_nascita = null;

		try {
			data_nascita = LocalDate.parse(dataNascita);
		} catch (Exception e) {
			formatException.setDataDiNascita();
		}

		if(data_nascita != null && data_nascita.isAfter(LocalDate.now().minusYears(18))) {
			formatException.setUtenteMinorenne();
		}
		
		
		if( Genere.fromInt(Integer.parseInt(sesso)) == null ) {
			formatException.setGenereNonValido();
		}
		
		if( !cittaDao.isCittaId(Integer.parseInt(citta)) ){
			formatException.setCittaNonValida();			
		}
		
		
		return formatException;
	}


	private void insertProfessioneUtente(Utente utente, String[] idProfessioni) {

		for( String p : idProfessioni ) {
			try {
				professioneUtenteDao.insertProfessioneUtente(utente.getId(), Integer.parseInt(p));
			} catch (NumberFormatException e) {

				e.printStackTrace();
			} catch (Exception e) {

				e.printStackTrace();
			}



		}


	}


}