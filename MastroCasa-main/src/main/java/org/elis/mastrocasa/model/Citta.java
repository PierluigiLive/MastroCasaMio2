package org.elis.mastrocasa.model;

public class Citta {
	private int id;
	private String nome;
	
	// COSTRUTTORI
	public Citta() {}

	public Citta(int id, String nome) {
		this.id = id;
		this.nome = nome;
	}

	// GETTER & SETTER
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
}
