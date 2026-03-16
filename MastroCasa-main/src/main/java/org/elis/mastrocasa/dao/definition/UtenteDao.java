package org.elis.mastrocasa.dao.definition;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.elis.mastrocasa.enums.Genere;
import org.elis.mastrocasa.enums.Utenza;
import org.elis.mastrocasa.model.Utente;

public interface UtenteDao {
	
	Long insertUser(Utente utente) throws Exception;
	
	void updatePasswordById(Long id,String password) throws Exception;
	
	void updateBiographyById(Long id,String bio) throws Exception;

	void updateTelephoneById(Long id,String telephon) throws Exception;

	void updateCapById(Long id,String cap) throws Exception;

	void updatePersonalDataById(Long id, String nome, String cognome, LocalDate dataDiNascita, String cf, String telefono, Genere genere) throws Exception;
	
	void setActiveById(Long id, Boolean active) throws Exception;
	
	
	Optional<Utente> findById(Long id) throws Exception;
	
	Optional<Utente> findByEmail(String email) throws Exception;

	Optional<Utente> findByEmailPassword(String email, String password) throws Exception;
	
	
	List<Utente> findWithFilters(Utenza utenza ,Integer professioneId, Integer cittaId, Integer maxPrezzo, int offset, int limit ) throws Exception;

    int countWithFilters(Utenza utenza , Integer professioneId, Integer cittaId, Integer maxPrezzo ) throws Exception;


}
