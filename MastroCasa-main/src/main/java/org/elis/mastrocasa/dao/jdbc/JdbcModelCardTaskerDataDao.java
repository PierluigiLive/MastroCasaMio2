package org.elis.mastrocasa.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.ModelCardTaskerDataDao;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.model.ModelCardTaskerData;
import org.elis.mastrocasa.model.Professione;
import org.elis.mastrocasa.model.Utente;

public class JdbcModelCardTaskerDataDao implements ModelCardTaskerDataDao{

	private DataSource ds;
	
	public JdbcModelCardTaskerDataDao(DataSource ds) {
		super();
		this.ds = ds;
	}



	@Override
	public Optional<ModelCardTaskerData> find(Utente utente, int idProfessione) throws Exception {
		String query = "";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        //st.setInt(1, id);
	        
	        try (ResultSet rs = st.executeQuery()) {
	            
	        	if (rs.next()) {
	        		//Professione professione = getProfessioneDataFromResultSet(rs);
	        		//return Optional.of(professione);
	        	}
	        }
	        
	        return Optional.empty();

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}

}
