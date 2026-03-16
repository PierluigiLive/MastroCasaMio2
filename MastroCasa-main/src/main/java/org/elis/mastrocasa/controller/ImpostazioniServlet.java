package org.elis.mastrocasa.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.elis.mastrocasa.dao.definition.CittaDao;
import org.elis.mastrocasa.dao.definition.DaoFactory;
import org.elis.mastrocasa.enums.Genere;
import org.elis.mastrocasa.model.Citta;
import org.elis.mastrocasa.model.Utente;

@WebServlet("/ImpostazioniServlet")
public class ImpostazioniServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	CittaDao cittaDao;
	@Override
	public void init() throws ServletException {
		cittaDao = DaoFactory.getInstance().getCittaDao();
		super.init();
	}
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("utente")==null) {
			response.sendRedirect(request.getContextPath()+"/login");
			return;
		}
		try {
			List<Citta> citta = cittaDao.findAll();
		}
		catch{
			
		}
		
		
		Utente utente = (Utente) session.getAttribute("utente");
		request.setAttribute("utente", utente);
		request.getRequestDispatcher("/WEB-INF/private_jsp/Impostazioni.jsp")
				.forward(request, response);
	}
	
	
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);			
		
		if(session == null || session.getAttribute("utente")==null) {
			response.sendRedirect(request.getContextPath()+"/login");
			return;
		}
		
		Utente utente = (Utente) session.getAttribute("utente");
		try {
			String nome = request.getParameter("nome");
			String cognome = request.getParameter("cognome");
			String telefono = request.getParameter("telefono");
			String bio = request.getParameter("bio");
			String genereStr = request.getParameter("genere");
			String dataNascitaStr = request.getParameter("dataDiNascita");
			String idCittaStr = request.getParameter("id_citta");
			
			
			if(nome!=null) utente.setNome(nome);
			if(cognome!=null) utente.setCognome(cognome);
			if(telefono!=null) utente.setTelefono(telefono);
			if(bio!=null) utente.setBio(bio);
			
			if(genereStr != null && !genereStr.isEmpty()) {
				utente.setGenere(Genere.valueOf(genereStr));
			}
			
			if(dataNascitaStr!=null && !dataNascitaStr.isEmpty()) {
				utente.setDataDiNascita(LocalDate.parse(dataNascitaStr));
			}
			
			if(idCittaStr!=null && !idCittaStr.isEmpty()) {
				utente.setId_citta(Integer.parseInt(idCittaStr));
			}
			
			// qui potrai collegare il DAO
            // DaoFactory.getDaoFactory().getUtenteDao().update(utente);
						
		} catch (Exception e){
			request.setAttribute("errore","Errore nell'aggiornamento dei dati");
		}
		
		request.setAttribute("utente", utente);
		request.getRequestDispatcher("WEB-INF/private_jsp/Impostazioni.jsp")
				.forward(request, response);
	}
	

}
