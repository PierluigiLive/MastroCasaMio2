package org.elis.mastrocasa.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.elis.mastrocasa.dao.definition.CittaDao;
import org.elis.mastrocasa.dao.definition.DaoFactory;
import org.elis.mastrocasa.dao.definition.PreferitiDao;
import org.elis.mastrocasa.dao.definition.ProfessioneUtenteDao;
import org.elis.mastrocasa.dao.definition.RecensioneDao;
import org.elis.mastrocasa.dao.definition.TaskDao;
import org.elis.mastrocasa.dao.definition.UtenteDao;
import org.elis.mastrocasa.dao.jdbc.JdbcDaoFactory;
import org.elis.mastrocasa.model.Citta;
import org.elis.mastrocasa.model.ModelCardTaskerData;
import org.elis.mastrocasa.model.Professione;
import org.elis.mastrocasa.model.Recensione;
import org.elis.mastrocasa.model.Utente;

@WebServlet("/profiloTasker")
public class ProfiloTaskerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		try {
			String idParameter = request.getParameter("id");
			
			if(idParameter == null) {
				response.sendRedirect("TrovaTasker");
				return;
			}
			
			Long taskerId = Long.parseLong(idParameter);
			
			DaoFactory factory = new JdbcDaoFactory();
			
			UtenteDao utenteDao = factory.getUtenteDao();
			RecensioneDao recensioneDao = factory.getRecensioneDao();
			ProfessioneUtenteDao professioneUtenteDao = factory.getProfessioneUtenteDao();
			PreferitiDao preferitiDao = factory.getPreferitiDao();
			CittaDao cittaDao = factory.getCittaDao();
			
			Optional<Utente> optionalUtente = utenteDao.findById(taskerId);
			
			if(!optionalUtente.isPresent()) {
				response.sendRedirect("TrovaTasker");
				return;
			}
			
			Utente utente = optionalUtente.get();
			
			
			List<Professione> professioni = professioneUtenteDao.findAllProfessioniByUtenteId(taskerId, 0, 10);
			utente.setProfessioni(professioni);
			
			
			List<Recensione> recensioni = recensioneDao.findAllByTaskerId(taskerId, 0, 10);
			
			int numeroRecensioni = recensioneDao.countByTaskerId(taskerId);
			
			float mediaPunteggio = recensioneDao.averagePunteggioByTaskerId(taskerId);
			
			
			int numeroPreferiti = preferitiDao.conutByUserId(taskerId);
			
			Citta citta = null;
			if(utente.getId_citta() != null) {
				Optional<Citta> optionalCitta = cittaDao.findById(utente.getId_citta());
				if(optionalCitta.isPresent()) {
					citta = optionalCitta.get();
				}
			}
			
		
			ModelCardTaskerData model = new ModelCardTaskerData();
			
			TaskDao taskDao = factory.getTaskDao();
			int numeroTaskCompletati = taskDao.countCompletedByTaskerId(taskerId);
			model.setCountTaskCompletati(numeroTaskCompletati);
			model.setUtente(utente);
			model.setRecensioni(recensioni);
			model.setCountRecensioni(numeroRecensioni);
			model.setPunteggioMedio(new BigDecimal(mediaPunteggio));
			model.setCountPreferiti(numeroPreferiti);
			model.setCitta(citta);
			
			request.setAttribute("tasker", model);
			request.getRequestDispatcher("/ProfiloTasker.jsp").forward(request, response);
			
		} catch (Exception e ) {
			e.printStackTrace();
			throw new ServletException("Errore nel carimento del profilo tasker", e);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
