package org.elis.mastrocasa.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.lang.foreign.Linker.Option;
import java.util.Optional;

import org.elis.mastrocasa.dao.definition.UtenteDao;
import org.elis.mastrocasa.dao.exception.NotFoundException;
import org.elis.mastrocasa.dao.jdbc.JdbcUtenteDao;
import org.elis.mastrocasa.enums.ErrorType;
import org.elis.mastrocasa.enums.Utenza;
import org.elis.mastrocasa.model.Utente;
import org.elis.mastrocasa.utility.DataSourceConfig;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	@Override		
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("/public_jsp/Login.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		UtenteDao utenteDAO = new JdbcUtenteDao(DataSourceConfig.getDataSource());
		
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		try {
			Optional<Utente> oUtente = utenteDAO.findByEmailPassword(email, password);
			
			if( oUtente.isPresent() ) {
				Utente utente = oUtente.get();
				
				HttpSession session = request.getSession();
				session.setAttribute("user", utente);
				
				if( utente.getUtenza() == Utenza.UTENTE ) {
					response.sendRedirect(request.getContextPath()+"/home");
				}
				else if( utente.getUtenza() == Utenza.PROFESSIONISTA ) {
					response.sendRedirect(request.getContextPath()+"/tasker");
				}
				
			}
			else {
				throw new NotFoundException();
			}
			
		} catch(NotFoundException e) {
			request.setAttribute("error", ErrorType.NOT_FOUND_EXCEPTION );
			request.getRequestDispatcher("/public_jsp/Login.jsp").forward(request, response);
		}		
		catch(Exception e) {
		}
	}

}
