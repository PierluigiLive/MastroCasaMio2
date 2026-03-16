package org.elis.mastrocasa.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Recensione {

	private Long id;
	
	private String titolo;
	private String descrizione;
	private BigDecimal punteggio;
	private LocalDateTime createdAt;
	
	private Long idCliente;
	private Long idTasker;

	
	private String clienteNome;
	private String clienteCognome;
	
	
	public Recensione() {};
	
	public Recensione(Long id, String titolo, String descrizione, BigDecimal punteggio, LocalDateTime createdAt,
			Long idCliente, Long idTasker) {
		super();
		this.id = id;
		this.titolo = titolo;
		this.descrizione = descrizione;
		this.punteggio = punteggio;
		this.createdAt = createdAt;
		this.idCliente = idCliente;
		this.idTasker = idTasker;
	}

	
	
	public String getClienteNome() {
		return clienteNome;
	}

	public void setClienteNome(String clienteNome) {
		this.clienteNome = clienteNome;
	}

	public String getClienteCognome() {
		return clienteCognome;
	}

	public void setClienteCognome(String clienteCognome) {
		this.clienteCognome = clienteCognome;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public BigDecimal getPunteggio() {
		return punteggio;
	}

	public void setPunteggio(BigDecimal punteggio) {
		this.punteggio = punteggio;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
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

	@Override
	public int hashCode() {
		return Objects.hash(createdAt, descrizione, id, idCliente, idTasker, punteggio, titolo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Recensione other = (Recensione) obj;
		return Objects.equals(createdAt, other.createdAt) && Objects.equals(descrizione, other.descrizione)
				&& Objects.equals(id, other.id) && Objects.equals(idCliente, other.idCliente)
				&& Objects.equals(idTasker, other.idTasker) && Objects.equals(punteggio, other.punteggio)
				&& Objects.equals(titolo, other.titolo);
	}

	@Override
	public String toString() {
		return "Recensione [id=" + id + ", titolo=" + titolo + ", descrizione=" + descrizione + ", punteggio="
				+ punteggio + ", createdAt=" + createdAt + ", idCliente=" + idCliente + ", idTasker=" + idTasker + "]";
	}
	
	
	
	
	
	

	
	
}
