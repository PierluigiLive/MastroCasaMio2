package org.elis.mastrocasa.dao.jdbc;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.PreferitiDao;
import org.elis.mastrocasa.dao.exception.AlreadyExistsException;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.dao.exception.FormatException;
import org.elis.mastrocasa.enums.Genere;
import org.elis.mastrocasa.enums.Utenza;
import org.elis.mastrocasa.model.Utente;

public class JdbcPreferitiDao implements PreferitiDao {

	private DataSource ds;
	
	public JdbcPreferitiDao(DataSource ds) {
		super();
		this.ds = ds;
	}

	@Override
	public Long insertPreferiti(Long userId, Long taskerId) throws Exception {
		String query = "INSERT INTO preferiti(id_utente, id_tasker) VALUES( ?,? )";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS) 
		){
			
			st.setLong(1, userId );
			st.setLong(2, taskerId);
			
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
	public List<Utente> findAllTaskerByUserId(Long userId, int offset, int maxLen) throws Exception {
		String query = "SELECT u.id, u.email, u.ruolo, u.nome, u.cognome, u.nascita, u.cf, u.telefono, u.bio, u.genere, u.attivo, u.id_cap_citta, u.created_at FROM preferiti p INNER JOIN utente u ON p.id_tasker = u.id WHERE p.id_utente = ? LIMIT ? , ?";
	    
		List<Utente> utenti = null;
		
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	    	
	    	st.setLong(1, userId);
	    	st.setInt(2, offset);
	    	st.setInt(3, maxLen);
	        
	        try (ResultSet rs = st.executeQuery()) {
	        	utenti = new ArrayList<>();
	        	
	        	while(rs.next()) {
	        		utenti.add(getUtenteDataFromResultSet(rs));
	        	}
	        }
	        

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return utenti;
	}

	@Override
	public int conutByUserId(Long userId) throws Exception {
		String query = "SELECT COUNT(*) FROM preferiti WHERE id_utente = ?";


	    try (
	        Connection c = ds.getConnection();
	        PreparedStatement st = c.prepareStatement(query)
	    ) {

	        st.setLong(1, userId);

	        try (ResultSet rs = st.executeQuery()) {
	            if (rs.next()) {
	                return rs.getInt(1);
	            }
	        }

	        return 0;

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}

	@Override
	public int conutByTaskerId(Long taskerId) throws Exception {
		String query = "SELECT COUNT(*) FROM preferiti WHERE id_tasker = ?";

	    try (
	        Connection c = ds.getConnection();
	        PreparedStatement st = c.prepareStatement(query)
	    ) {

	        st.setLong(1, taskerId);

	        try (ResultSet rs = st.executeQuery()) {
	            if (rs.next()) {
	                return rs.getInt(1);
	            }
	        }

	        return 0;

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}

	public Utente getUtenteDataFromResultSet(ResultSet rs) throws SQLException{
	    Utente u = new Utente();
	    
	    u.setId(rs.getLong("id"));
	    u.setEmail(rs.getString("email"));
	    u.setNome(rs.getString("nome"));
	    u.setCognome(rs.getString("cognome"));
	    u.setCf(rs.getString("cf"));
	    u.setTelefono(rs.getString("telefono"));
	    u.setBio(rs.getString("bio"));
	    
	    Date nascita = rs.getDate("nascita");
	    if (nascita != null) {
	        u.setDataDiNascita(nascita.toLocalDate());
	    }

	    Timestamp created = rs.getTimestamp("created_at");
	    if (created != null) {
	        u.setCreated_at(created.toLocalDateTime());
	    }
	    u.setAttivo(rs.getBoolean("attivo"));
	    
	    u.setId_citta(rs.getInt("id_cap_citta"));

	    Integer ruolo = rs.getInt("ruolo");
	    u.setUtenza(Utenza.fromInt(ruolo)); 
	    
	    Integer genere = rs.getInt("genere");
	    u.setGenere(Genere.fromInt(genere)); 

	    return u;
	}
}
