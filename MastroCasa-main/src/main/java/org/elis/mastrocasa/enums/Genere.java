package org.elis.mastrocasa.enums;

public enum Genere {
	MASCHIO("Maschio"),
	FEMMINA("Femmina"),
	ALTRO("Altro");
	
	String msg;
	
	private Genere(String msg) {
		this.msg = msg;
	}

	public String getMsg() {
		return msg;
	}

	public static Genere fromInt(int valore) {
		if( valore >= Genere.values().length ) return null;
		return Genere.values()[valore];
    }
}
