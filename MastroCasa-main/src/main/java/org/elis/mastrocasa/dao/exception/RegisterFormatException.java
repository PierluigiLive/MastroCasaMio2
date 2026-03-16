package org.elis.mastrocasa.dao.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.elis.mastrocasa.enums.RegisterFormatError;

public class RegisterFormatException extends Exception{

	private static final long serialVersionUID = 1L;
	
	private Map<String, RegisterFormatError> errors;
	
	public RegisterFormatException() {
		errors = new HashMap<>() ;
	}
	
	public  Map<String, RegisterFormatError>  getErrors(){
		return errors;
	}
	
	public boolean hasErrors() {
		return errors != null && !errors.isEmpty();
	}
	
	public void setEmailNonValida () {
		errors.put("email",RegisterFormatError.EMAIL_NON_VALIDA);
	}
	
	public void setPasswordNonValida () {
		errors.put("pass", RegisterFormatError.PASSWORD_NON_VALIDA);
	}
	
	public void setTelefonoNonValido () {
		errors.put("tel", RegisterFormatError.TELEFONO_NON_VALIDO);
	}
	
	public void setCfNonValido () {
		errors.put("cf", RegisterFormatError.CODICE_FISCALE_NON_VALIDO);
	}
	
	public void setDataDiNascita () {
		errors.put("data",RegisterFormatError.DATA_NASCITA_NON_VALIDA);
	}
	
	public void setUtenteMinorenne () {
		errors.put("data",RegisterFormatError.UTENTE_MINORENNE);
	}
	
	public void setNomeNonValido () {
		errors.put("nome",RegisterFormatError.NOME_NON_VALIDO);
	}
	
	public void setCognomeNonValido () {
		errors.put("cognome",RegisterFormatError.COGNOME_NON_VALIDO);
	}

	public void setGenereNonValido() {
		errors.put("genere",RegisterFormatError.GENERE_NON_VALIDO);
	}

	public void setCittaNonValida() {
		errors.put("citta",RegisterFormatError.CITTA_NON_VALIDO);
	}
	

}
