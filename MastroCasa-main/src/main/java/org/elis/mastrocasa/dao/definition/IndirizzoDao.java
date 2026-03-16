package org.elis.mastrocasa.dao.definition;

import java.util.List;
import java.util.Optional;

import org.elis.mastrocasa.model.Indirizzo;

public interface IndirizzoDao {
	
	Long insertIndirizzo(Indirizzo indirizzo) throws Exception;
	
	Optional<Indirizzo> findById( Long id ) throws Exception;

	Optional<Indirizzo> findByVia( String via ) throws Exception;

	List<Indirizzo> findAllByIdUtente( Long id ) throws Exception;
	
}
