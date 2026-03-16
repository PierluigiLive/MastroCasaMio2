package org.elis.mastrocasa.dao.definition;

import java.util.List;
import java.util.Optional;

import org.elis.mastrocasa.model.Professione;

public interface ProfessioneUtenteDao {
	Long insertProfessioneUtente( Long idUtente, int idProfessione ) throws Exception;
	void deleteProfessioneUtente( Long idUtente, int idProfessione ) throws Exception;
	List<Professione> findAllProfessioniByUtenteId( Long idUtente, int offset, int limit  ) throws Exception;
	Optional<Professione> findProfessioneByProfessioneIdAndUtenteId( Long idProf, Long idUtente ) throws Exception;
}
