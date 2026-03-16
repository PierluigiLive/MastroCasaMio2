package org.elis.mastrocasa.model;

import java.util.Objects;

public class Indirizzo {
	private Long id;
	private String via;
	private String note;
	
	private Integer idCapCitta;
	private Integer idUtente;
	
	public Indirizzo(){}

	public Indirizzo(Long id, String via, String note, Integer idCapCitta) {
		super();
		this.id = id;
		this.via = via;
		this.note = note;
		this.idCapCitta = idCapCitta;
	}
	public Indirizzo(Long id, String via, String note, Integer idCapCitta, Integer idUtente) {
		super();
		this.id = id;
		this.via = via;
		this.note = note;
		this.idCapCitta = idCapCitta;
		this.idUtente = idUtente;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getVia() {
		return via;
	}

	public void setVia(String via) {
		this.via = via;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public Integer getIdCapCitta() {
		return idCapCitta;
	}

	public void setIdCapCitta(Integer idCapCitta) {
		this.idCapCitta = idCapCitta;
	}

	public Integer getIdUtente() {
		return idUtente;
	}

	public void setIdUtente(Integer idUtente) {
		this.idUtente = idUtente;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, idCapCitta, idUtente, note, via);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Indirizzo other = (Indirizzo) obj;
		return id == other.id && Objects.equals(idCapCitta, other.idCapCitta)
				&& Objects.equals(idUtente, other.idUtente) && Objects.equals(note, other.note)
				&& Objects.equals(via, other.via);
	}

	@Override
	public String toString() {
		return "Indirizzo [id=" + id + ", via=" + via + ", note=" + note + ", idCapCitta=" + idCapCitta + ", idUtente="
				+ idUtente + "]";
	}
	
	

}
