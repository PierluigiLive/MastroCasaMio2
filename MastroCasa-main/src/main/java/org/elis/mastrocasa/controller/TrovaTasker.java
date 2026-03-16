package org.elis.mastrocasa.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.elis.mastrocasa.dao.definition.CittaDao;
import org.elis.mastrocasa.dao.definition.DaoFactory;
import org.elis.mastrocasa.dao.definition.PreferitiDao;
import org.elis.mastrocasa.dao.definition.ProfessioneDao;
import org.elis.mastrocasa.dao.definition.ProfessioneUtenteDao;
import org.elis.mastrocasa.dao.definition.RecensioneDao;
import org.elis.mastrocasa.dao.definition.UtenteDao;
import org.elis.mastrocasa.dao.definition.VeicoloDao;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.enums.ErrorType;
import org.elis.mastrocasa.enums.Utenza;
import org.elis.mastrocasa.model.Citta;
import org.elis.mastrocasa.model.ModelCardTaskerData;
import org.elis.mastrocasa.model.Professione;
import org.elis.mastrocasa.model.Utente;
import org.elis.mastrocasa.model.Veicolo;


@WebServlet("/ricerca")
public class TrovaTasker extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private UtenteDao  utenteDao;
	private CittaDao   cittaDao;
	private VeicoloDao veicoloDao;
	private PreferitiDao preferitiDao;
	private ProfessioneDao professioneDao;
	private RecensioneDao  recensioneDao;
	private ProfessioneUtenteDao  professioneUtenteDao;
	
	@Override
	public void init() throws ServletException {
		this.utenteDao = DaoFactory.getInstance().getUtenteDao();
		this.cittaDao  = DaoFactory.getInstance().getCittaDao();
		this.professioneDao  = DaoFactory.getInstance().getProfessioneDao();
		this.recensioneDao   = DaoFactory.getInstance().getRecensioneDao();
		this.professioneUtenteDao  = DaoFactory.getInstance().getProfessioneUtenteDao();
		this.veicoloDao  = DaoFactory.getInstance().getVeicoloDao();
		this.preferitiDao  = DaoFactory.getInstance().getPreferitiDao();
		super.init();
	}
      
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		final int cardPerPagina = 12;

		
		Integer professioneId = null;
		Integer cittaId = null;
		Integer maxPrezzo = null;
		Integer page = 1;

		String professioneParam = request.getParameter("professione");
		if (professioneParam != null) {
		    professioneId = Integer.parseInt(professioneParam);
		}
		
		String cittaParam = request.getParameter("citta");
		if (cittaParam != null) {
			cittaId = Integer.parseInt(cittaParam);
		}
		
		String maxPrezzoParam = request.getParameter("budget");
		if (maxPrezzoParam != null) {
			maxPrezzo = Integer.parseInt(maxPrezzoParam);
		}
		
		String pageParam = request.getParameter("page");
		if (pageParam != null) {
			page = Integer.parseInt(pageParam);
		}
		

		
		try {
			
			Integer countUtenti = utenteDao.countWithFilters(Utenza.PROFESSIONISTA, professioneId, cittaId, maxPrezzo);

			List<Utente> utenti = utenteDao.findWithFilters(
					Utenza.PROFESSIONISTA,
			        professioneId,
			        cittaId,
			        maxPrezzo,
			        cardPerPagina * (page - 1),
			        cardPerPagina
			);
			
			
			List<ModelCardTaskerData> cards = null;
			if( utenti != null ) {
				cards = findAllTaskerInfo( utenti, professioneId);
				
				if( cards != null ) {
					request.setAttribute("taskers", cards);
				}
			}
			
			if( professioneId != null ) {
				request.setAttribute("professioneAttuale", professioneDao.findById(professioneId).get());				
			}
			
			request.setAttribute("nTasker", countUtenti);
			int pages = (int) Math.ceil((double) countUtenti / cardPerPagina);
			request.setAttribute("nPage", pages);
			request.setAttribute("citta", cittaDao.findAll());
			request.setAttribute("professioni", professioneDao.findWholeProfessioniTree());
			
			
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
		
		
		request.getRequestDispatcher("/WEB-INF/private_jsp/TrovaTasker.jsp")
										.forward(request, response);
	}
		

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}
	
	
	private List<ModelCardTaskerData> findAllTaskerInfo( List<Utente> utenti, Integer professioneId ){
		List<ModelCardTaskerData> cards = new ArrayList<>();
		
		
		
		
		for( Utente u : utenti  ) {
			ModelCardTaskerData card = new ModelCardTaskerData();
			
			try {
				

				u.setProfessioni(findProfessioneUtente(u.getId()));
				card.setVeicoli( findVeicoliByUserid(u.getId()) );
				card.setCountPreferiti( findCountPreferitiByTaskerId(u.getId()) );
				card.setRecensioni( recensioneDao.findAllByTaskerIdOrderByPunteggioDesc(u.getId(), 0, 5) );
				card.setPunteggioMedio( new BigDecimal( recensioneDao.averagePunteggioByTaskerId(u.getId())));
				card.setCountRecensioni( recensioneDao.countByTaskerId(u.getId()) );
				card.setCitta( findCittaById(u.getId_citta()) );
				card.setUtente(u);
				card.setTariffaOraria( card.getTariffa(professioneId));
			
				cards.add(card);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}		
		
		return cards;
	}
	

	private Citta findCittaById(int id) throws Exception {
		return cittaDao.findById(id).get();
	}
	
	private List<Professione> findProfessioneUtente(Long idUtente) throws Exception {
		return professioneUtenteDao.findAllProfessioniByUtenteId(idUtente, 0, 50);
	}
	private List<Veicolo> findVeicoliByUserid(Long id) throws Exception {
		return veicoloDao.findAllByUtenteId(id);
	}

	private int findCountPreferitiByTaskerId(Long id) throws Exception {
		return preferitiDao.conutByTaskerId(id);
	}


	private List<Professione> groupProfessioni(List<Professione> professioni){
		List<Professione> grouppedProfessioni = professioni.stream()
													.filter(p -> p.getIdProfessionePadre() == null)
													.toList();
		
		for( Professione p : professioni ) {
			if( p.getIdProfessionePadre() != null ) {
				
				for(Professione gp : grouppedProfessioni) {
					if( gp.getId() == p.getIdProfessionePadre() ) {
						gp.aggiungiSottoProfessione(p);
						break;
					}
				}
			}
		}		
		
		return grouppedProfessioni;
	 }
	

}
