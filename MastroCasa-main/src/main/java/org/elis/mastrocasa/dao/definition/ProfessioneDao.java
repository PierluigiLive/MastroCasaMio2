package org.elis.mastrocasa.dao.definition;

import java.util.List;
import java.util.Optional;

import org.elis.mastrocasa.model.Professione;

public interface ProfessioneDao {
	
	Optional<Professione> findById(int id) throws Exception;
	
	Optional<Professione> findByName(String name) throws Exception;

	List<Professione> findAllProfessioni(int offset, int maxLen) throws Exception;
	List<Professione> findWholeProfessioniTree() throws Exception;
	
	Integer  insertProfessione( Professione professione ) throws Exception;
	
	void deleteProfessioneById(int id) throws Exception;
	
}
