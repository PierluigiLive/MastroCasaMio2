package org.elis.mastrocasa.dao.definition;

public interface VeicoloUtenteDao {
	
	Long insertVeicoloUtente( Long clientId, int veicoloId ) throws Exception;
	
	void deleteVeicoloUtente( Long clientId, int veicoloId ) throws Exception;

}
