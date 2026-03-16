package org.elis.mastrocasa.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.VeicoloUtenteDao;
import org.elis.mastrocasa.dao.exception.AlreadyExistsException;
import org.elis.mastrocasa.dao.exception.FormatException;
import org.elis.mastrocasa.dao.exception.NotFoundException;

public class JdbcVeicoloUtenteDao implements VeicoloUtenteDao {
	private DataSource ds;

	public JdbcVeicoloUtenteDao(DataSource ds) {
		super();
		this.ds = ds;
	}

	@Override
	public Long insertVeicoloUtente(Long clientId, int veicoloId) throws Exception {
		String query = "INSERT INTO recensione(id_utente, id_veicolo) VALUES( ?,? )";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS) 
		){
			
			st.setLong(1, clientId);
			st.setLong(2, veicoloId);
			
			
			st.executeUpdate();
			
            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }

            return null;
	        
		}catch (SQLException e) {
            int vendorCode = e.getErrorCode();
            
            // Duplicati (MySQL 1062)
            if (vendorCode == 1062) {
                throw new AlreadyExistsException();
            }
            
            // Vincoli (MySQL 3819 per CHECK o 1452 per FK)
            if (vendorCode == 3819 || vendorCode == 1452) {
                throw new FormatException();
            }
            
            // Errore generico/Infrastruttura
            throw new Exception();
        }
	}

	@Override
	public void deleteVeicoloUtente(Long clientId, int veicoloId) throws Exception {
		String query = "DELETE FROM veicolo_utente WHERE id_utente=? AND id_veicolo=?";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query) 
		){
			
			st.setLong(1, clientId);
			st.setInt(2, veicoloId);
			
			int rowsAffected = st.executeUpdate();
	        
	        if (rowsAffected == 0) {
	        	throw new NotFoundException();
	        }
		}catch (SQLException e) {
            int vendorCode = e.getErrorCode();
            
            // Duplicati (MySQL 1062)
            if (vendorCode == 1062) {
                throw new AlreadyExistsException();
            }
            
            // Vincoli (MySQL 3819 per CHECK o 1452 per FK)
            if (vendorCode == 3819 || vendorCode == 1452) {
                throw new FormatException();
            }
            
            // Errore generico/Infrastruttura
            throw new Exception();
        }
	}
	
	 
	
	
	
}
