package org.elis.mastrocasa.dao.jdbc;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.UtenteDao;
import org.elis.mastrocasa.dao.exception.AlreadyExistsException;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.dao.exception.FormatException;
import org.elis.mastrocasa.dao.exception.NotFoundException;
import org.elis.mastrocasa.enums.Genere;
import org.elis.mastrocasa.enums.Utenza;
import org.elis.mastrocasa.model.Utente;

public class JdbcUtenteDao implements UtenteDao {
	private DataSource ds;

	
	public JdbcUtenteDao(DataSource ds) {
		super();
		this.ds = ds;
	}


	@Override
	public Long insertUser(Utente utente) throws AlreadyExistsException,FormatException, Exception {
		
		String query = "INSERT INTO utente(email, password, ruolo, nome, cognome, nascita, cf, telefono, bio, genere, id_citta) VALUES( ?,?,?,?,?,?,?,?,?,?,? )";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS) 
		){
			
			st.setString(1, utente.getEmail());
			st.setString(2, utente.getPassword());
			st.setInt   (3, utente.getUtenza().ordinal());
			st.setString(4, utente.getNome());
			st.setString(5, utente.getCognome());
			st.setDate  (6, Date.valueOf(utente.getDataDiNascita()));
			st.setString(7, utente.getCf());
			st.setString(8, utente.getTelefono());
			if (utente.getBio() == null || utente.getBio().isEmpty()) {
			    st.setNull(9, java.sql.Types.VARCHAR);
			} else {
			    st.setString(9, utente.getBio());
			}
			st.setInt   (10, utente.getGenere().ordinal());
			st.setInt   (11, utente.getId_citta());
			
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
	public void updatePasswordById(Long id, String password) throws FormatException, NotFoundException,Exception {
		String query = "UPDATE utente SET password=? WHERE id=?";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query) 
		){
			
			st.setString(1, password);
			st.setLong  (2, id);
			
			int rowsAffected = st.executeUpdate();
	        
	        if (rowsAffected == 0) {
	        	throw new NotFoundException();
	        }
		} catch (SQLException e) {
	        int vendorCode = e.getErrorCode();
	        
	        // Vincoli (MySQL 3819 per CHECK o 1452 per FK)
	        if (vendorCode == 3819 || vendorCode == 1452) {
	            throw new FormatException();
	        }
	        
	        // Errore generico/Infrastruttura
	        throw new Exception();
	    }
	}

	@Override
	public void updateBiographyById(Long id, String bio) throws FormatException, NotFoundException, Exception {
		String query = "UPDATE utente SET bio=? WHERE id=?";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query) 
		){
			
			st.setString(1, bio);
			st.setLong  (2, id);
			
			int rowsAffected = st.executeUpdate();
	        
	        if (rowsAffected == 0) {
	        	throw new NotFoundException();
	        }
		} catch (SQLException e) {
	        int vendorCode = e.getErrorCode();
	        
	        // Vincoli (MySQL 3819 per CHECK o 1452 per FK)
	        if (vendorCode == 3819 || vendorCode == 1452) {
	            throw new FormatException();
	        }
	        
	        // Errore generico/Infrastruttura
	        throw new Exception();
	    }
		
	}


	@Override
	public void updateTelephoneById(Long id, String telephon) throws FormatException, NotFoundException, AlreadyExistsException,Exception {
		String query = "UPDATE utente SET telefono=? WHERE id=?";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query) 
		){
			
			st.setString(1, telephon);
			st.setLong  (2, id);
			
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
	public void updateCapById(Long id, String cap) throws Exception {
        String query = "UPDATE utente u JOIN cap_citta c ON c.cap = ? SET u.id_citta = c.id WHERE u.id = ?";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query) 
		){
			
			st.setString(1, cap);
			st.setLong  (2, id);
			
			int rowsAffected = st.executeUpdate();
	        
	        if (rowsAffected == 0) {
	        	throw new NotFoundException();
	        }
		}catch (SQLException e) {
            int vendorCode = e.getErrorCode();
            
            // Vincoli (MySQL 3819 per CHECK o 1452 per FK)
            if (vendorCode == 3819 || vendorCode == 1452) {
                throw new FormatException();
            }
            
            // Errore generico/Infrastruttura
            throw new Exception();
        }
	}


	@Override
	public void updatePersonalDataById(Long id, String nome, String cognome, LocalDate dataDiNascita, String cf, String telefono, Genere genere) throws Exception {
		String query = "UPDATE utente SET nome=?, cognome=?, nascita=?, cf=?, telefono=?, genere=? WHERE id=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setString(1, nome);
	        st.setString(2, cognome);
	        st.setDate  (3, Date.valueOf(dataDiNascita));
	        st.setString(4, cf);
	        st.setString(5, telefono);
	        st.setInt(6, genere.ordinal());
	        st.setLong(7, id);
	        
	        int rowsAffected = st.executeUpdate();
	        
	        if (rowsAffected == 0) {
	            throw new NotFoundException();
	        }
	        
	    } catch (SQLException e) {
	        int vendorCode = e.getErrorCode();
	        
	        // Conflitto su campi UNIQUE 
	        if (vendorCode == 1062) {
	            throw new AlreadyExistsException();
	        }
	        
	        // Violazione vincoli
	        if (vendorCode == 3819){
	            throw new FormatException();
	        }
            
            // Errore generico/Infrastruttura
            throw new Exception();
        }
	}


	@Override
	public void setActiveById(Long id, Boolean active) throws FormatException, NotFoundException, Exception{
		String query = "UPDATE utente SET attivo=? WHERE id=?";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query) 
		){
			
			st.setBoolean(1, active);
			st.setLong  (2, id);
			
			int rowsAffected = st.executeUpdate();
	        
	        if (rowsAffected == 0) {
	        	throw new NotFoundException();
	        }
		}catch (SQLException e) {
            int vendorCode = e.getErrorCode();
            
            // Vincoli (MySQL 3819 per CHECK o 1452 per FK)
            if (vendorCode == 3819 || vendorCode == 1452) {
                throw new FormatException();
            }
            
            // Errore generico/Infrastruttura
            throw new Exception();
        }
		
	}


	@Override
	public Optional<Utente> findById(Long id) throws DatabaseAccessException {
	    String query = "SELECT id, email, ruolo, nome, cognome, nascita, cf, telefono, bio, genere, attivo, id_citta, created_at FROM utente WHERE id=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setLong(1, id);
	        
	        try (ResultSet rs = st.executeQuery()) {
	            
	        	if (rs.next()) {
	        		Utente u = getUtenteDataFromResultSet(rs);
	        		
	        	    return Optional.of(u);
	        	}
	        }
	        
	        return Optional.empty();

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}


	@Override
	public Optional<Utente> findByEmail(String email) throws DatabaseAccessException {
		String query = "SELECT id, email, ruolo, nome, cognome, nascita, cf, telefono, bio, genere, attivo, id_citta, created_at FROM utente WHERE email=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setString(1, email);
	        
	        try (ResultSet rs = st.executeQuery()) {
	            
	        	if (rs.next()) {
	        		Utente u = getUtenteDataFromResultSet(rs);
	        	    return Optional.of(u);
	        	}
	        }
	        
	        return Optional.empty();

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}


	@Override
	public Optional<Utente> findByEmailPassword(String email, String password) throws DatabaseAccessException{
		String query = "SELECT id, email, ruolo, nome, cognome, nascita, cf, telefono, bio, genere, attivo, id_citta, created_at FROM utente WHERE email=? AND password=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	    	st.setString(1, email);
	        st.setString(2, password);
	        
	        try (ResultSet rs = st.executeQuery()) {
	            
	        	if (rs.next()) {
	        		Utente u = getUtenteDataFromResultSet(rs);
	        	    return Optional.of(u);
	        	}
	        }
	        
	        return Optional.empty();

	    }catch (SQLException e) {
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
	    
	    u.setId_citta(rs.getInt("id_citta"));

	    Integer ruolo = rs.getInt("ruolo");
	    u.setUtenza(Utenza.fromInt(ruolo)); 
	    
	    Integer genere = rs.getInt("genere");
	    u.setGenere(Genere.fromInt(genere)); 

	    return u;
	}





	@Override
	public List<Utente> findWithFilters(Utenza utenza, Integer professioneId, Integer cittaId, Integer maxPrezzo, int offset, int limit) throws Exception {
	    List<Utente> utenti = new ArrayList<>();

	    StringBuilder sql = new StringBuilder(
	    	    "SELECT DISTINCT u.id, u.email, u.ruolo, u.nome, u.cognome, u.nascita, u.cf, u.telefono, u.bio, u.genere, u.attivo, u.id_citta, u.created_at " +
	    	    "FROM utente u " +
	    	    "INNER JOIN professione_utente pu ON pu.id_utente = u.id " +
	    	    "INNER JOIN professione p ON pu.id_professione = p.id " + 
	    	    "WHERE u.ruolo = ?"
	    	);

	    List<Object> params = new ArrayList<>();
	    if (utenza == null) {
	        throw new IllegalArgumentException();
	    }
	    params.add(utenza.ordinal());

	    if (professioneId != null) {
	        sql.append(" AND p.id = ?");
	        params.add(professioneId);
	    }

	    if (cittaId != null) {
	        sql.append(" AND u.id_citta = ?");
	        params.add(cittaId);
	    }

	    if (maxPrezzo != null) {
	        sql.append(" AND pu.tariffa_oraria <= ?");
	        params.add(maxPrezzo);
	    }

	    sql.append(" LIMIT ? , ?");
	    params.add(offset);
	    params.add(limit);

	    try (Connection c = ds.getConnection();
	         PreparedStatement st = c.prepareStatement(sql.toString())) {

	        // Imposta i parametri dinamici
	        int index = 1;
	        for (Object p : params) {
	            st.setObject(index++, p);
	        }

	        // Esegui la query
	        try (ResultSet rs = st.executeQuery()) {
	            while (rs.next()) {
	                utenti.add(getUtenteDataFromResultSet(rs));
	            }
	        }

	    } catch (SQLException e) {
	        // Mostriamo stack trace per debug
	        e.printStackTrace();
	        // Lanciamo eccezione custom
	        throw new DatabaseAccessException();
	    }

	    return utenti;
	}

	@Override
	public int countWithFilters(Utenza utenza,Integer professioneId, Integer cittaId, Integer maxPrezzo) throws Exception {
		StringBuilder sql = new StringBuilder("SELECT COUNT(DISTINCT u.id) FROM utente u INNER JOIN professione_utente pu ON pu.id_utente = u.id INNER JOIN professione p ON pu.id_professione = p.id WHERE ruolo=?");
		List<Object> params = new ArrayList<>();
		params.add(utenza.ordinal());

	    if(professioneId != null){
	        sql.append(" AND p.id = ? ");
	        params.add(professioneId);
	    }
	
	    if(cittaId != null){
	        sql.append(" AND u.id_citta = ?");
	        params.add(cittaId);
	    }
	
	    if(maxPrezzo != null){
	        sql.append(" AND pu.tariffa_oraria <= ?");
	        params.add(maxPrezzo);
	    }
	
		
	    try (
	        Connection c = ds.getConnection();
	        PreparedStatement st = c.prepareStatement(sql.toString())
	    ) {
	    	
	        int index = 1;
	        for(Object p : params){
	        	st.setObject(index++, p);
	        }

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

		
	
}
