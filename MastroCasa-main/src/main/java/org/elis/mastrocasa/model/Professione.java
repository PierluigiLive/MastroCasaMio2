package org.elis.mastrocasa.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Professione {
	private Integer  id;
    private String nome;
    private Integer idProfessionePadre;
    private Long idImmagine;
    
    private BigDecimal tariffaOrariaSuggerita;
    private BigDecimal tariffaOraria;

    private List<Professione> sottoProfessioni;

    public Professione() {
    }   

	public Professione(Integer  id, String nome, Integer idProfessionePadre, Long idImmagine,
			BigDecimal tariffaOrariaSuggerita, List<Professione> sottoProfessioni) {
		super();
		this.id = id;
		this.nome = nome;
		this.idProfessionePadre = idProfessionePadre;
		this.idImmagine = idImmagine;
		this.tariffaOrariaSuggerita = tariffaOrariaSuggerita;
		this.sottoProfessioni = sottoProfessioni;
	}

	public Professione(Integer  id, String nome, Integer idProfessionePadre, Long idImmagine,
			BigDecimal tariffaOrariaSuggerita) {
		super();
		this.id = id;
		this.nome = nome;
		this.idProfessionePadre = idProfessionePadre;
		this.idImmagine = idImmagine;
		this.tariffaOrariaSuggerita = tariffaOrariaSuggerita;
	}

	public Professione(Integer id) {
		super();
		this.id = id;
	}


	// metodo per aggiungere sotto-professione
    public void aggiungiSottoProfessione(Professione professione) {

        if (professione == null) {
            return;
        }
        
        if( sottoProfessioni == null ) {
        	sottoProfessioni = new ArrayList<>();
        }

        // controllo se già presente
        for (Professione p : sottoProfessioni) {
            if (p.getId() == professione.getId()) {
                return;
            }
        }

        sottoProfessioni.add(professione);
    }



    
	public BigDecimal getTariffaOraria() {
		return tariffaOraria;
	}

	public void setTariffaOraria(BigDecimal tariffaOraria) {
		this.tariffaOraria = tariffaOraria;
	}

	public Integer  getId() {
		return id;
	}



	public void setId(Integer  id) {
		this.id = id;
	}



	public String getNome() {
		return nome;
	}



	public void setNome(String nome) {
		this.nome = nome;
	}



	public Integer getIdProfessionePadre() {
		return idProfessionePadre;
	}



	public void setIdProfessionePadre(Integer idProfessionePadre) {
		this.idProfessionePadre = idProfessionePadre;
	}



	public Long getIdImmagine() {
		return idImmagine;
	}



	public void setIdImmagine(Long idImmagine) {
		this.idImmagine = idImmagine;
	}



	public BigDecimal getTariffaOrariaSuggerita() {
		return tariffaOrariaSuggerita;
	}



	public void setTariffaOrariaSuggerita(BigDecimal tariffaOrariaSuggerita) {
		this.tariffaOrariaSuggerita = tariffaOrariaSuggerita;
	}



	public List<Professione> getSottoProfessioni() {
		return sottoProfessioni;
	}



	public void setSottoProfessioni(List<Professione> sottoProfessioni) {
		this.sottoProfessioni = sottoProfessioni;
	}



	@Override
	public int hashCode() {
		return Objects.hash(id, idImmagine, idProfessionePadre, nome, sottoProfessioni, tariffaOrariaSuggerita);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Professione other = (Professione) obj;
		return id == other.id && Objects.equals(idImmagine, other.idImmagine)
				&& Objects.equals(idProfessionePadre, other.idProfessionePadre) && Objects.equals(nome, other.nome)
				&& Objects.equals(sottoProfessioni, other.sottoProfessioni)
				&& Objects.equals(tariffaOrariaSuggerita, other.tariffaOrariaSuggerita);
	}



	@Override
	public String toString() {
		return "Professione [id=" + id + ", nome=" + nome + ", idProfessionePadre=" + idProfessionePadre
				+ ", idImmagine=" + idImmagine + ", tariffaOrariaSuggerita=" + tariffaOrariaSuggerita
				+ ", sottoProfessioni=" + sottoProfessioni + "]";
	}


    
	
}
