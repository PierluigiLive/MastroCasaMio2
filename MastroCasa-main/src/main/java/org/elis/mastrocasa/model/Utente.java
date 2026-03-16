package org.elis.mastrocasa.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.elis.mastrocasa.enums.Genere;
import org.elis.mastrocasa.enums.Utenza;

public class Utente {
	private Long id;
	
	private String email;
	private String password;
	private Utenza utenza;
	private LocalDateTime created_at;
	
	private String nome;
	private String cognome;
	private LocalDate dataDiNascita;
	private String cf;
	private String telefono;
	private String bio;
	private Genere genere;
	private Boolean attivo;
	private Integer id_citta;
	
	private List<Professione> professioni;
	
	
	public Utente(Long id, String email, String password, Utenza utenza, LocalDateTime created_at, String nome,
			String cognome, LocalDate dataDiNascita, String cf, String telefono, String bio, Genere genere,
			Boolean attivo, Integer id_citta) {
		super();
		this.id = id;
		this.email = email;
		this.password = password;
		this.utenza = utenza;
		this.created_at = created_at;
		this.nome = nome;
		this.cognome = cognome;
		this.dataDiNascita = dataDiNascita;
		this.cf = cf;
		this.telefono = telefono;
		this.bio = bio;
		this.genere = genere;
		this.attivo = attivo;
		this.id_citta = id_citta;
	}
	
	public Utente(Long id, String email, String password, Utenza utenza, String nome,
			String cognome, LocalDate dataDiNascita, String cf, String telefono, String bio, Genere genere,
			Boolean attivo, Integer id_citta) {
		super();
		this.id = id;
		this.email = email;
		this.password = password;
		this.utenza = utenza;
		this.nome = nome;
		this.cognome = cognome;
		this.dataDiNascita = dataDiNascita;
		this.cf = cf;
		this.telefono = telefono;
		this.bio = bio;
		this.genere = genere;
		this.attivo = attivo;
		this.id_citta = id_citta;
	}
	
	
	public Utente(Long id, String email, Utenza utenza, String nome,
			String cognome, LocalDate dataDiNascita, String cf, String telefono, Genere genere,
			Boolean attivo, Integer id_citta) 
	{
		super();
		this.id = id;
		this.email = email;
		this.utenza = utenza;
		this.nome = nome;
		this.cognome = cognome;
		this.dataDiNascita = dataDiNascita;
		this.cf = cf;
		this.telefono = telefono;
		this.genere = genere;
		this.attivo = attivo;
		this.id_citta = id_citta;
	}
	
	public Utente(Long id, String email, Utenza utenza, String nome,
			String cognome, LocalDate dataDiNascita, String cf, String telefono, String bio, Genere genere,
			Boolean attivo, Integer id_citta) {
		super();
		this.id = id;
		this.email = email;
		this.utenza = utenza;
		this.nome = nome;
		this.cognome = cognome;
		this.dataDiNascita = dataDiNascita;
		this.cf = cf;
		this.telefono = telefono;
		this.genere = genere;
		this.attivo = attivo;
		this.id_citta = id_citta;
	}
	
    public void aggiungiProfessione(Professione professione) {

        if (professione == null) {
            return;
        }
        
        if( professioni == null ) {
        	professioni = new ArrayList<>();
        }

        // controllo se già presente
        
        if( !professioni.stream().anyMatch(t -> t.getId() == professione.getId())){
        	professioni.add(professione);
        }
        
        
//        for (Professione p : professioni) {
//            if (p.getId() == professione.getId()) {
//                return;
//            }
//        }

    }
    
    public String formatProfessioni() {
        if (professioni == null || professioni.isEmpty()) {
        	return "";
        }
        return professioni.stream()
        		.map(Professione::getNome)
        		.collect(Collectors.joining(", "));
    }
	
	
	public List<Professione> getProfessioni() {
		return professioni;
	}

	public void setProfessioni(List<Professione> professioni) {
		this.professioni = professioni;
	}

	public Utente(){}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Utenza getUtenza() {
		return utenza;
	}

	public void setUtenza(Utenza utenza) {
		this.utenza = utenza;
	}

	public LocalDateTime getCreated_at() {
		return created_at;
	}

	public void setCreated_at(LocalDateTime created_at) {
		this.created_at = created_at;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public LocalDate getDataDiNascita() {
		return dataDiNascita;
	}

	public void setDataDiNascita(LocalDate dataDiNascita) {
		this.dataDiNascita = dataDiNascita;
	}

	public String getCf() {
		return cf;
	}

	public void setCf(String cf) {
		this.cf = cf;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public Genere getGenere() {
		return genere;
	}

	public void setGenere(Genere genere) {
		this.genere = genere;
	}

	public Boolean getAttivo() {
		return attivo;
	}

	public void setAttivo(Boolean attivo) {
		this.attivo = attivo;
	}

	public Integer getId_citta() {
		return id_citta;
	}

	public void setId_citta(Integer id_citta) {
		this.id_citta = id_citta;
	}

	@Override
	public int hashCode() {
		return Objects.hash(attivo, bio, cf, cognome, created_at, dataDiNascita, email, genere, id, id_citta, nome,
				password, telefono, utenza);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Utente other = (Utente) obj;
		return Objects.equals(attivo, other.attivo) && Objects.equals(bio, other.bio) && Objects.equals(cf, other.cf)
				&& Objects.equals(cognome, other.cognome) && Objects.equals(created_at, other.created_at)
				&& Objects.equals(dataDiNascita, other.dataDiNascita) && Objects.equals(email, other.email)
				&& genere == other.genere && Objects.equals(id, other.id) && Objects.equals(id_citta, other.id_citta)
				&& Objects.equals(nome, other.nome) && Objects.equals(password, other.password)
				&& Objects.equals(telefono, other.telefono) && utenza == other.utenza;
	}

	@Override
	public String toString() {
		return "Utente [id=" + id + ", email=" + email + ", password=" + password + ", utenza=" + utenza
				+ ", created_at=" + created_at + ", nome=" + nome + ", cognome=" + cognome + ", dataDiNascita="
				+ dataDiNascita + ", cf=" + cf + ", telefono=" + telefono + ", bio=" + bio + ", genere=" + genere
				+ ", attivo=" + attivo + ", id_citta=" + id_citta + "]";
	}
	
	

	
}
