package org.elis.mastrocasa.dao.definition;

import java.util.List;
import java.util.Optional;

import org.elis.mastrocasa.model.Recensione;

public interface RecensioneDao {

	Long insertRecensione( Recensione recensione ) throws Exception;
	
	Optional<Recensione> findById( Long id ) throws Exception;

	List<Recensione> findAllByTaskerId( Long id, int offset, int maxLen  ) throws Exception;
	int countByTaskerId(Long id) throws Exception;
	
	List<Recensione> findAllByTaskerIdOrderByPunteggioAsc( Long id, int offset, int maxLen ) throws Exception;
	
	List<Recensione> findAllByTaskerIdOrderByPunteggioDesc( Long id, int offset, int maxLen ) throws Exception;

	List<Recensione> findAllByTaskerIdOrderByDateAsc( Long id, int offset, int maxLen ) throws Exception;

	List<Recensione> findAllByTaskerIdOrderByDateDesc( Long id, int offset, int maxLen ) throws Exception;
	
	List<Recensione> findAllByClientId( Long id, int offset, int maxLen  ) throws Exception;
	int countByClientId(Long id) throws Exception;

	List<Recensione> findAllByClientIdOrderByPunteggioAsc( Long id, int offset, int maxLen ) throws Exception;

	List<Recensione> findAllByClientIdOrderByPunteggioDesc( Long id, int offset, int maxLen ) throws Exception;
	
	List<Recensione> findAllByClientIdOrderByDateAsc( Long id, int offset, int maxLen ) throws Exception;

	List<Recensione> findAllByClientIdOrderByDateDesc( Long id, int offset, int maxLen ) throws Exception;

	float averagePunteggioByTaskerId(Long id) throws Exception;
	
	
	
}
