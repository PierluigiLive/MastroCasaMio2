package org.elis.mastrocasa.dao.definition;

import java.util.Optional;

import org.elis.mastrocasa.model.ModelCardTaskerData;
import org.elis.mastrocasa.model.Utente;

public interface ModelCardTaskerDataDao {
	Optional<ModelCardTaskerData> find(Utente utente, int idProfessione) throws Exception;
}
