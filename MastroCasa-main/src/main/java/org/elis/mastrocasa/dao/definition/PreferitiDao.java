package org.elis.mastrocasa.dao.definition;

import java.util.List;

import org.elis.mastrocasa.model.Utente;

public interface PreferitiDao {

	Long insertPreferiti( Long userId, Long taskerId) throws Exception;

	List<Utente> findAllTaskerByUserId( Long userId, int offset, int maxLen ) throws Exception;
	int conutByUserId( Long userId ) throws Exception;
	
	
	int conutByTaskerId( Long taskerId ) throws Exception;
	
}
