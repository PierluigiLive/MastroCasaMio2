package org.elis.mastrocasa.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.VeicoloDao;
import org.elis.mastrocasa.dao.exception.AlreadyExistsException;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.dao.exception.FormatException;
import org.elis.mastrocasa.dao.exception.NotFoundException;
import org.elis.mastrocasa.model.Professione;
import org.elis.mastrocasa.model.Veicolo;

public class JdbcVeicoloDao implements VeicoloDao {
	private DataSource ds;
	
	public JdbcVeicoloDao(DataSource ds) {
		super();
		this.ds = ds;
	}


	@Override
	public Integer insertVeicolo(Veicolo veicolo) throws Exception {
		String query = "INSERT INTO professione(tpo) VALUES( ? )";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS) 
		){
			
			st.setString(1, veicolo.getTipo());
			
			st.executeUpdate();
			
            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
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
	public Optional<Veicolo> findById(int id) throws Exception {
		String query = "SELECT id, tipo FROM veicolo WHERE id=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setInt(1, id);
	        
	        try (ResultSet rs = st.executeQuery()) {
	            
	        	if (rs.next()) {
	        		Veicolo veicolo = getVeicoloDataFromResultSet(rs);
	        		return Optional.of(veicolo);
	        	}
	        }
	        
	        return Optional.empty();

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }

	}

	@Override
	public Optional<Veicolo> findByName(String name) throws Exception {
		String query = "SELECT id, tipo FROM veicolo WHERE tipo=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setString(1, name);
	        
	        try (ResultSet rs = st.executeQuery()) {
	            
	        	if (rs.next()) {
	        		Veicolo veicolo = getVeicoloDataFromResultSet(rs);
	        		return Optional.of(veicolo);
	        	}
	        }
	        
	        return Optional.empty();

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }

	}

	@Override
	public List<Veicolo> findAllByUtenteId(Long id) throws Exception {
		String query = "SELECT v.id, v.tipo FROM veicolo v INNER JOIN veicolo_utente vu ON vu.id_veicolo = v.id WHERE vu.id_utente = ?";
	    
		List<Veicolo> veicoli = null;
		
	    try (Connection c = ds.getConnection(); 
	        PreparedStatement st = c.prepareStatement(query)) {
	        
	    	st.setLong(1, id);

	    	
	        try (ResultSet rs = st.executeQuery()) {
	        	veicoli = new ArrayList<>();
	        	
	        	while(rs.next()) {
	        		veicoli.add(getVeicoloDataFromResultSet(rs));
	        	}
	        }
	        

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return veicoli;
	}

	@Override
	public List<Veicolo> findAll() throws Exception {
		String query = "SELECT id, tipo FROM veicolo";
	    
		List<Veicolo> veicoli = null;
		
	    try (Connection c = ds.getConnection(); 
	        PreparedStatement st = c.prepareStatement(query)) {

	    	
	        try (ResultSet rs = st.executeQuery()) {
	        	veicoli = new ArrayList<>();
	        	
	        	while(rs.next()) {
	        		veicoli.add(getVeicoloDataFromResultSet(rs));
	        	}
	        }
	        

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return veicoli;
	}
	
	private Veicolo getVeicoloDataFromResultSet( ResultSet rs) throws SQLException {
		Veicolo veicolo = new Veicolo();
		
		veicolo.setId( rs.getInt("id") );
		veicolo.setTipo( rs.getString("tipo") );
		
		return veicolo;
	}



}
