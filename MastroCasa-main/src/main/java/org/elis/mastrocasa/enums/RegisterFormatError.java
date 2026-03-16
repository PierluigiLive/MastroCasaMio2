package org.elis.mastrocasa.enums;

public enum RegisterFormatError {

	EMAIL_NON_VALIDA("Email non valida"),
	PASSWORD_NON_VALIDA("Password non valida"),
	TELEFONO_NON_VALIDO("Numero di telefono non valido"),
	CODICE_FISCALE_NON_VALIDO("Codice fiscale non valido"),
	DATA_NASCITA_NON_VALIDA("Data di nascita non valida"),
	UTENTE_MINORENNE("Bisogna avere la maggiore etá"),
	NOME_NON_VALIDO("Riempire il campo"),
	COGNOME_NON_VALIDO("Riempire il campo"),
	GENERE_NON_VALIDO("Genere non valido"),
	CITTA_NON_VALIDO("Citta non valida");
	
	private String msg;

	private RegisterFormatError(String msg) {
		this.msg = msg;
	}

	public String getMsg() {
		return msg;
	}

}


