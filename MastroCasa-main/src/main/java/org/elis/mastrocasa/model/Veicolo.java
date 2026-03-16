package org.elis.mastrocasa.model;

import java.util.Objects;

public class Veicolo {
	private int id;
	private String tipo;
	
	public Veicolo(int id, String tipo) {
		super();
		this.id = id;
		this.tipo = tipo;
	}
	
	public Veicolo(String tipo) {
		super();
		this.tipo = tipo;
	}
	
	
	public Veicolo() {
		super();
	}

	public int getId() {
		return id;
	}

	public String getTipo() {
		return tipo;
	}
	
	

	public void setId(int id) {
		this.id = id;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, tipo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Veicolo other = (Veicolo) obj;
		return id == other.id && Objects.equals(tipo, other.tipo);
	}

	@Override
	public String toString() {
		return "Veicolo [id=" + id + ", tipo=" + tipo + "]";
	}

	
	
	
}
