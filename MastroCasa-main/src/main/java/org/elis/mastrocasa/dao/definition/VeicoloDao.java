package org.elis.mastrocasa.dao.definition;

import java.util.List;
import java.util.Optional;

import org.elis.mastrocasa.model.Veicolo;

public interface VeicoloDao {
	
	Integer insertVeicolo(Veicolo veicolo) throws Exception;
	
	Optional<Veicolo> findById( int id ) throws Exception;

	Optional<Veicolo> findByName( String name ) throws Exception;
	
	List<Veicolo> findAllByUtenteId( Long id ) throws Exception;

	List<Veicolo> findAll() throws Exception;
	
	
}
