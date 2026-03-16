package org.elis.mastrocasa.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class ModelCardTaskerData {
	private Utente utente;
	private Citta citta;
	private List<Veicolo> veicoli;
	private Integer countPreferiti;
	private BigDecimal punteggioMedio;
	private Integer countRecensioni;
	private List<Recensione> recensioni;
	private BigDecimal tariffaOraria;
	private Integer countTaskCompletati;
	
	
	public ModelCardTaskerData() {}

	
    public String formatVeicoli(){
        if (veicoli == null || veicoli.isEmpty()) {
        	return "";
        }
        return veicoli.stream()
        		.map(Veicolo::getTipo)
        		.collect(Collectors.joining(", "));
    }
    
    public BigDecimal getTariffa(Integer idProfessione){
    	
    	BigDecimal tariffa = new BigDecimal(0);
    	
    	
    	if (utente.getProfessioni() != null && !utente.getProfessioni().isEmpty()) {
    		
    		Optional<Professione> oProfessione;
    		
    		if( idProfessione != null){
    			oProfessione = utente.getProfessioni().stream()
    	                .filter(p -> p.getId().equals(idProfessione)) // Usa .equals per Integer
    	                .findFirst();
    		}
    		else {
    			oProfessione = utente.getProfessioni().stream()
    					.min(Comparator.comparing(Professione::getTariffaOraria));
    		}
    		
    		if(oProfessione.isPresent()) {
    			tariffa = oProfessione.get().getTariffaOraria();
    		}
    	}

    	
    	return tariffa;
    }
	
	public int getFullStars() {
        if(punteggioMedio == null) return 0;
        return punteggioMedio.intValue(); // prende solo la parte intera
    }

    /** Ritorna true se c'è una mezza stella */
    public boolean hasHalfStar() {
        if(punteggioMedio == null) return false;
        BigDecimal fractional = punteggioMedio.remainder(BigDecimal.ONE);
        return fractional.compareTo(new BigDecimal("0.5")) >= 0;
    }

    /** Ritorna il numero di stelle vuote */
    public int getEmptyStars() {
        return 5 - getFullStars() - (hasHalfStar() ? 1 : 0);
    }

    /** Ritorna punteggio formattato come stringa con 1 decimale */
    public String getPunteggioFormattato() {
        if(punteggioMedio == null) return "0.0";
        return punteggioMedio.setScale(1, RoundingMode.HALF_UP).toString();
    }
	
    
    

	public BigDecimal getTariffaOraria() {
		return tariffaOraria;
	}


	public void setTariffaOraria(BigDecimal tariffaOraria) {
		this.tariffaOraria = tariffaOraria;
	}


	public Citta getCitta() {
		return citta;
	}


	public void setCitta(Citta citta) {
		this.citta = citta;
	}


	public Utente getUtente() {
		return utente;
	}

	public void setUtente(Utente utente) {
		this.utente = utente;
	}

	public List<Veicolo> getVeicoli() {
		return veicoli;
	}

	public void setVeicoli(List<Veicolo> veicoli) {
		this.veicoli = veicoli;
	}

	public Integer getCountPreferiti() {
		return countPreferiti;
	}

	public void setCountPreferiti(Integer countPreferiti) {
		this.countPreferiti = countPreferiti;
	}

	public BigDecimal getPunteggioMedio() {
		return punteggioMedio;
	}

	public void setPunteggioMedio(BigDecimal punteggioMedio) {
		this.punteggioMedio = punteggioMedio;
	}

	public Integer getCountRecensioni() {
		return countRecensioni;
	}

	public void setCountRecensioni(Integer countRecensioni) {
		this.countRecensioni = countRecensioni;
	}

	public List<Recensione> getRecensioni() {
		return recensioni;
	}

	public void setRecensioni(List<Recensione> recensioni) {
		this.recensioni = recensioni;
	}
	
	public Integer getCountTaskCompletati() {
		return countTaskCompletati;
	}
	
	public void setCountTaskCompletati(Integer countTaskCompletati) {
		this.countTaskCompletati = countTaskCompletati;
	}

	@Override
	public int hashCode() {
		return Objects.hash(citta, countPreferiti, countRecensioni, punteggioMedio, recensioni, tariffaOraria, utente,
				veicoli);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ModelCardTaskerData other = (ModelCardTaskerData) obj;
		return Objects.equals(citta, other.citta) && Objects.equals(countPreferiti, other.countPreferiti)
				&& Objects.equals(countRecensioni, other.countRecensioni)
				&& Objects.equals(punteggioMedio, other.punteggioMedio) && Objects.equals(recensioni, other.recensioni)
				&& Objects.equals(tariffaOraria, other.tariffaOraria) && Objects.equals(utente, other.utente)
				&& Objects.equals(veicoli, other.veicoli);
	}


	@Override
	public String toString() {
		return "ModelCardTaskerData [utente=" + utente + ", citta=" + citta + ", veicoli=" + veicoli
				+ ", countPreferiti=" + countPreferiti + ", punteggioMedio=" + punteggioMedio + ", countRecensioni="
				+ countRecensioni + ", recensioni=" + recensioni + ", tariffaOraria=" + tariffaOraria + "]";
	}



	
	
	
	
	
}
