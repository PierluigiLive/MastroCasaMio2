package org.elis.mastrocasa.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.IndirizzoDao;
import org.elis.mastrocasa.dao.exception.AlreadyExistsException;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.dao.exception.FormatException;
import org.elis.mastrocasa.dao.exception.NotFoundException;
import org.elis.mastrocasa.model.Indirizzo;

public class JdbcIndirizzoDao implements IndirizzoDao{
	DataSource ds = null;
			
	public JdbcIndirizzoDao(DataSource ds) {
		super();
		this.ds = ds;
	}

	@Override
	public Long insertIndirizzo(Indirizzo indirizzo) throws Exception {
		String query = "INSERT INTO indirizzo(via, note, id_cap_citta, id_utente) VALUES( ?,?,?,? )";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS) 
		){
			
			st.setString(1, indirizzo.getVia());
			st.setString(2, indirizzo.getNote());
			st.setInt   (3, indirizzo.getIdCapCitta());
			
			if (indirizzo.getIdUtente() != null) {
			    st.setInt(4, indirizzo.getIdUtente());
			} else {
			    st.setNull(4, java.sql.Types.INTEGER);
			}
			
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
	public Optional<Indirizzo> findById(Long id) throws Exception {
		String query = "SELECT id, via, note, id_cap_citta, id_utente FROM indirizzo WHERE id=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setLong(1, id);
	        
	        try (ResultSet rs = st.executeQuery()) {
	            
	        	if (rs.next()) {
	        		Indirizzo indirizzo = getIndirizzoDataFromResultSet(rs);
	        		return Optional.of(indirizzo);
	        	}
	        }
	        
	        return Optional.empty();

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}

	@Override
	public Optional<Indirizzo> findByVia(String via) throws Exception {
		String query = "SELECT id, via, note, id_cap_citta, id_utente FROM indirizzo WHERE via=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setString(1, via);
	        
	        try (ResultSet rs = st.executeQuery()) {
	        	if (rs.next()) {
	        		Indirizzo indirizzo = getIndirizzoDataFromResultSet(rs);
	        		return Optional.of(indirizzo);
	        	}
	        }
	        
	        return Optional.empty();

	    }catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}

	@Override
	public List<Indirizzo> findAllByIdUtente(Long id) throws Exception {
		String query = "SELECT id, nome, id_professione, id_utente FROM indirizzo WHERE id_utente=?";
	    
		List<Indirizzo> indirizzo = null;
		
	    try (Connection c = ds.getConnection(); 
	        PreparedStatement st = c.prepareStatement(query)) {
	    	
	    	st.setLong(1, id);
	    	
	        try (ResultSet rs = st.executeQuery()) {
	        	indirizzo = new ArrayList<>();
	        	
	        	while(rs.next()) {
	        		indirizzo.add(getIndirizzoDataFromResultSet(rs));
	        	}
	        }
	        

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return indirizzo;
	}

	
	private Indirizzo getIndirizzoDataFromResultSet(ResultSet rs) throws SQLException{
		Indirizzo indirizzo = new Indirizzo();
		
		indirizzo.setId(rs.getLong("id"));
		indirizzo.setIdCapCitta(rs.getInt("id_cap_citta"));
		indirizzo.setIdUtente(rs.getInt("id_utente"));
		indirizzo.setVia(rs.getString("via"));
		indirizzo.setNote(rs.getString("note"));
		
		return indirizzo;
	}


}
