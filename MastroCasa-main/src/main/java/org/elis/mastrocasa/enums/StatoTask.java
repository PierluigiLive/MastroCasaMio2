package org.elis.mastrocasa.enums;

public enum StatoTask {
	IN_ATTESA_DI_CONFERMA,
	ANNULLATA,
	RIFIUTATA,
	IN_CORSO,
	COMPLETATA;
	
	public static StatoTask fromInt(int valore) {
		if( valore >= StatoTask.values().length ) return null;
		return StatoTask.values()[valore];
    }
}
