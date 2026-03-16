package org.elis.mastrocasa.enums;

public enum Utenza {
	UTENTE,
	PROFESSIONISTA,
	ADMIN;	
	
	public static Utenza fromInt(int valore) {
		if( valore >= Utenza.values().length ) return null;
		return Utenza.values()[valore];
    }
}
