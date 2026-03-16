package org.elis.mastrocasa.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

import org.elis.mastrocasa.enums.StatoTask;

public class Task {
	private Long id;
	
	private LocalDateTime createdAt;
	
	private String descrizione;
	private LocalDate data;
	private LocalTime orarioInizio;
	private LocalTime orarioFine;
	private StatoTask stato;
	
	private Long idCliente;
	private Long idTasker;
	private Integer idProfessione;
	private Long idIndirizzo;
	
		
	public Task() {
		super();
	}


	public Task(Long id, LocalDateTime createdAt, String descrizione, LocalDate data, LocalTime orarioInizio,
			LocalTime orarioFine, StatoTask stato, Long idCliente, Long idTasker, Integer idProfessione,
			Long idIndirizzo) {
		super();
		this.id = id;
		this.createdAt = createdAt;
		this.descrizione = descrizione;
		this.data = data;
		this.orarioInizio = orarioInizio;
		this.orarioFine = orarioFine;
		this.stato = stato;
		this.idCliente = idCliente;
		this.idTasker = idTasker;
		this.idProfessione = idProfessione;
		this.idIndirizzo = idIndirizzo;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}


	public String getDescrizione() {
		return descrizione;
	}


	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}


	public LocalDate getData() {
		return data;
	}


	public void setData(LocalDate data) {
		this.data = data;
	}


	public LocalTime getOrarioInizio() {
		return orarioInizio;
	}


	public void setOrarioInizio(LocalTime orarioInizio) {
		this.orarioInizio = orarioInizio;
	}


	public LocalTime getOrarioFine() {
		return orarioFine;
	}


	public void setOrarioFine(LocalTime orarioFine) {
		this.orarioFine = orarioFine;
	}


	public StatoTask getStato() {
		return stato;
	}


	public void setStato(StatoTask stato) {
		this.stato = stato;
	}


	public Long getIdCliente() {
		return idCliente;
	}


	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}


	public Long getIdTasker() {
		return idTasker;
	}


	public void setIdTasker(Long idTasker) {
		this.idTasker = idTasker;
	}


	public Integer getIdProfessione() {
		return idProfessione;
	}


	public void setIdProfessione(Integer idProfessione) {
		this.idProfessione = idProfessione;
	}


	public Long getIdIndirizzo() {
		return idIndirizzo;
	}


	public void setIdIndirizzo(Long idIndirizzo) {
		this.idIndirizzo = idIndirizzo;
	}


	@Override
	public String toString() {
		return "Task [id=" + id + ", createdAt=" + createdAt + ", descrizione=" + descrizione + ", data=" + data
				+ ", orarioInizio=" + orarioInizio + ", orarioFine=" + orarioFine + ", stato=" + stato + ", idCliente="
				+ idCliente + ", idTasker=" + idTasker + ", idProfessione=" + idProfessione + ", idIndirizzo="
				+ idIndirizzo + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(createdAt, data, descrizione, id, idCliente, idIndirizzo, idProfessione, idTasker,
				orarioFine, orarioInizio, stato);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Task other = (Task) obj;
		return Objects.equals(createdAt, other.createdAt) && Objects.equals(data, other.data)
				&& Objects.equals(descrizione, other.descrizione) && Objects.equals(id, other.id)
				&& Objects.equals(idCliente, other.idCliente) && Objects.equals(idIndirizzo, other.idIndirizzo)
				&& Objects.equals(idProfessione, other.idProfessione) && Objects.equals(idTasker, other.idTasker)
				&& Objects.equals(orarioFine, other.orarioFine) && Objects.equals(orarioInizio, other.orarioInizio)
				&& stato == other.stato;
	}
	
	
	
	
	
	
}
