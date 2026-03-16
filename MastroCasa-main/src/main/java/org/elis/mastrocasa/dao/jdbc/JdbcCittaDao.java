package org.elis.mastrocasa.dao.jdbc;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.CittaDao;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.enums.Genere;
import org.elis.mastrocasa.enums.Utenza;
import org.elis.mastrocasa.model.Citta;
import org.elis.mastrocasa.model.Utente;

public class JdbcCittaDao implements CittaDao{

	private DataSource ds;
	
	
	
	public JdbcCittaDao(DataSource ds) {
		super();
		this.ds = ds;
	}



	@Override
	public List<Citta> findAll() throws Exception {
		String query = "SELECT id, nome FROM citta";
	    
		List<Citta> citta = new ArrayList<>();
		
	    try (Connection c = ds.getConnection(); 
	        PreparedStatement st = c.prepareStatement(query)) {

	        try (ResultSet rs = st.executeQuery()) {
	        	
	        	while(rs.next()) {
	        		citta.add(getCittaDataFromResultSet(rs));
	        	}
	        }
	        

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return citta;
	}


	@Override
	public Optional<Citta> findById(int id) throws Exception {
		String query = "SELECT id, nome FROM citta WHERE id=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setInt(1, id);
	        
	        try (ResultSet rs = st.executeQuery()) {
	            
	        	if (rs.next()) {
	        		Citta citta = getCittaDataFromResultSet(rs);
	        	    return Optional.of(citta);
	        	}
	        }
	        
	        return Optional.empty();

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}
	
	public Citta getCittaDataFromResultSet(ResultSet rs) throws SQLException{
	    Citta c = new Citta();
	    
	    c.setId(rs.getInt("id"));
	    c.setNome(rs.getString("nome"));
	    
	    return c;
	}



	@Override
	public boolean isCittaId(int id) throws Exception {
	    String query = "SELECT 1 FROM citta WHERE id = ?";

	    try (Connection c = ds.getConnection();
	         PreparedStatement st = c.prepareStatement(query)) {

	        st.setInt(1, id);

	        try (ResultSet rs = st.executeQuery()) {
	            return rs.next(); // true se esiste almeno una riga
	        }

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}


}
