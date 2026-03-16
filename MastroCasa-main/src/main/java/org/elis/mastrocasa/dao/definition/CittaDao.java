package org.elis.mastrocasa.dao.definition;

import java.util.List;
import java.util.Optional;

import org.elis.mastrocasa.model.Citta;

public interface CittaDao {
	Optional<Citta> findById(int id) throws Exception;
	List<Citta> findAll() throws Exception;
	boolean isCittaId(int id) throws Exception;
}
