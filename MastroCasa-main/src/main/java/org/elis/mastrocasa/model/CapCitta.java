package org.elis.mastrocasa.model;

public class CapCitta {

	private int id;
	private int idCitta;
	private Citta citta;
	
	// COSTRUTTORI
	public CapCitta(int id, int idCitta, Citta citta) {
		super();
		this.id = id;
		this.idCitta = idCitta;
		this.citta = citta;
	}

	// GETTER & SETTER
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdCitta() {
		return idCitta;
	}

	public void setIdCitta(int idCitta) {
		this.idCitta = idCitta;
	}

	public Citta getCitta() {
		return citta;
	}

	public void setCitta(Citta citta) {
		this.citta = citta;
	}
	
	

}
