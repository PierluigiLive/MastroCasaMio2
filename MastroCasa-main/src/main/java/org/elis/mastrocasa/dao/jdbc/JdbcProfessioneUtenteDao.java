package org.elis.mastrocasa.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;
import javax.xml.crypto.Data;

import org.elis.mastrocasa.dao.definition.ProfessioneUtenteDao;
import org.elis.mastrocasa.dao.exception.AlreadyExistsException;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.dao.exception.FormatException;
import org.elis.mastrocasa.dao.exception.NotFoundException;
import org.elis.mastrocasa.model.Citta;
import org.elis.mastrocasa.model.Professione;

public class JdbcProfessioneUtenteDao implements ProfessioneUtenteDao{
	private DataSource ds;

    public JdbcProfessioneUtenteDao(DataSource ds) {
        this.ds = ds;
    }

    @Override
    public Long insertProfessioneUtente(Long idUtente, int idProfessione) throws Exception {

        String query = "INSERT INTO professione_utente(id_utente, id_professione) VALUES (?, ?)";

        try (
            Connection c = ds.getConnection();
            PreparedStatement st = c.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
        ) {

            st.setLong(1, idUtente);
            st.setInt(2, idProfessione);

            st.executeUpdate();

            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }

            return null;

        } catch (SQLException e) {

            int vendorCode = e.getErrorCode();

            // duplicati
            if (vendorCode == 1062) {
                throw new AlreadyExistsException();
            }

            // vincoli FK o CHECK
            if (vendorCode == 3819 || vendorCode == 1452) {
                throw new FormatException();
            }

            throw new Exception(e);
        }
    }

	@Override
	public void deleteProfessioneUtente(Long idUtente, int idProfessione) throws Exception {
		String query = "DELETE FROM professione_utente WHERE id_utente=? AND id_professione=?";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query) 
		){
			
			st.setLong(1, idUtente);
			st.setInt(2, idProfessione);
			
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

	@Override
	public List<Professione> findAllProfessioniByUtenteId(Long idUtente, int offset, int limit) throws Exception {
		String query = "SELECT p.id, p.nome, p.tariffa_oraria_suggerita, p.id_professione, p.id_immagine, pu.tariffa_oraria FROM professione p INNER JOIN professione_utente pu ON pu.id_professione = p.id WHERE pu.id_utente=? LIMIT ?,?";
	    
		List<Professione> professioni = null;
		
	    try (Connection c = ds.getConnection(); 
	        PreparedStatement st = c.prepareStatement(query)) {
	    	
	    	st.setLong(1, idUtente);
	    	st.setInt(2, offset);
	    	st.setInt(3, limit);

	        try (ResultSet rs = st.executeQuery()) {
	        	professioni = new ArrayList<>();
	        	
	        	while(rs.next()) {
	        		professioni.add(getProfessioneDataFromResultSet(rs));
	        	}
	        }
	        

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return professioni;
	}

	@Override
	public Optional<Professione> findProfessioneByProfessioneIdAndUtenteId( Long idProf, Long idUtente) throws Exception {
		String query = "SELECT p.id, p.nome, p.tariffa_oraria_suggerita, p.id_professione, p.id_immagine, pu.tariffa_oraria FROM professione INNER JOIN professione_utente pu ON pu.id_professione = p.id WHERE p.id=? AND pu.id_utente=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	    	st.setLong(1, idProf);
	        st.setLong(2, idUtente);
	        
	        try (ResultSet rs = st.executeQuery()) {
	            
	        	if (rs.next()) {
	        		Professione professione = getProfessioneDataFromResultSet(rs);
	        	    return Optional.of(professione);
	        	}
	        }
	        
	        return Optional.empty();

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}
	
	private Professione getProfessioneDataFromResultSet( ResultSet rs ) throws SQLException{
		Professione professione = new Professione();
		
		professione.setId  (rs.getInt("id"));
		professione.setNome(rs.getString("nome"));
		professione.setIdProfessionePadre(rs.getInt("id_professione"));
		professione.setIdImmagine(rs.getLong("id_immagine"));
		professione.setTariffaOrariaSuggerita( rs.getBigDecimal("tariffa_oraria_suggerita"));
		professione.setTariffaOraria( rs.getBigDecimal("tariffa_oraria"));
		
		return professione;
	}

}
