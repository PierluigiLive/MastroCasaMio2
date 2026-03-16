package org.elis.mastrocasa.dao.jdbc;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.RecensioneDao;
import org.elis.mastrocasa.dao.exception.AlreadyExistsException;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.dao.exception.FormatException;
import org.elis.mastrocasa.model.Recensione;

public class JdbcRecensioneDao implements RecensioneDao {

	private DataSource ds;
	
	public JdbcRecensioneDao(DataSource ds) {
		super();
		this.ds = ds;
	}
	

	@Override
	public Long insertRecensione(Recensione recensione) throws Exception {
		String query = "INSERT INTO recensione(titolo, descrizione, punteggio, id_cliente, id_tasker) VALUES( ?,?,?,?,? )";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS) 
		){
			
			if( recensione.getTitolo() == null || recensione.getTitolo().isBlank() ) {
				st.setNull(1, java.sql.Types.VARCHAR);
			}
			else {
				st.setString(1, recensione.getTitolo());
			}
			
			if( recensione.getDescrizione() == null || recensione.getDescrizione().isBlank() ) {
				st.setNull(2, java.sql.Types.VARCHAR);
			}
			else {
				st.setString(2, recensione.getDescrizione());
			}
			
			st.setBigDecimal(3, recensione.getPunteggio());
			st.setLong(4, recensione.getIdCliente());
			st.setLong(5, recensione.getIdTasker());
			
			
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
	public Optional<Recensione> findById(Long id) throws Exception {
		String query = "SELECT id, titolo, descrizione, punteggio, id_cliente, id_tasker, created_at FROM recensione WHERE id=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setLong(1, id);
	        
	        try (ResultSet rs = st.executeQuery()) {
	            
	        	if (rs.next()) {
	        		Recensione r = getRecensioneDataFromResultSet(rs);
	        	    return Optional.of(r);
	        	}
	        }
	        
	        return Optional.empty();

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}

	@Override
	public List<Recensione> findAllByTaskerId(Long id, int offset, int maxLen) throws Exception {
		return findAllBy("id_tasker", id, "", offset, maxLen);
	}

	@Override
	public List<Recensione> findAllByTaskerIdOrderByPunteggioAsc(Long id, int offset, int maxLen) throws Exception {
		return findAllBy("id_tasker", id, "ORDER BY punteggio ASC", offset, maxLen);
	}

	@Override
	public List<Recensione> findAllByTaskerIdOrderByPunteggioDesc(Long id, int offset, int maxLen) throws Exception {
		return findAllBy("id_tasker", id, "ORDER BY punteggio DESC", offset, maxLen);
	}

	@Override
	public List<Recensione> findAllByTaskerIdOrderByDateAsc(Long id, int offset, int maxLen) throws Exception {
		return findAllBy("id_tasker", id, "ORDER BY created_at ASC", offset, maxLen);
	}

	@Override
	public List<Recensione> findAllByTaskerIdOrderByDateDesc(Long id, int offset, int maxLen) throws Exception {
		return findAllBy("id_tasker", id, "ORDER BY created_at DESC", offset, maxLen);
	}

	@Override
	public List<Recensione> findAllByClientId(Long id, int offset, int maxLen) throws Exception {
		return findAllBy("id_cliente", id, "", offset, maxLen);
	}

	@Override
	public List<Recensione> findAllByClientIdOrderByPunteggioAsc(Long id, int offset, int maxLen) throws Exception {
		return findAllBy("id_cliente", id, "ORDER BY punteggio ASC", offset, maxLen);
	}

	@Override
	public List<Recensione> findAllByClientIdOrderByPunteggioDesc(Long id, int offset, int maxLen) throws Exception {
		return findAllBy("id_cliente", id, "ORDER BY punteggio DESC", offset, maxLen);
	}

	@Override
	public List<Recensione> findAllByClientIdOrderByDateAsc(Long id, int offset, int maxLen) throws Exception {
		return findAllBy("id_cliente", id, "ORDER BY created_at ASC", offset, maxLen);
	}

	@Override
	public List<Recensione> findAllByClientIdOrderByDateDesc(Long id, int offset, int maxLen) throws Exception {
		return findAllBy("id_cliente", id, "ORDER BY created_at DESC", offset, maxLen);
	}

	public float averagePunteggioByTaskerId(Long id) throws Exception {
	    String query = "SELECT AVG(punteggio) FROM recensione WHERE id_tasker=?";

	    try (
	        Connection c = ds.getConnection();
	        PreparedStatement st = c.prepareStatement(query)
	    ) {
	        st.setLong(1, id);

	        try (ResultSet rs = st.executeQuery()) {
	            if (rs.next()) {
	                BigDecimal avg = rs.getBigDecimal(1);
	                if (avg != null) {
	                    // Arrotondiamo a 1 cifra decimale con RoundingMode.HALF_UP
	                    return avg.setScale(1, RoundingMode.HALF_UP).floatValue();
	                }
	            }
	        }

	        return 0f;

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}
	private List<Recensione> findAllBy( String parentId, Long id, String orderBy, int offset, int maxLen  ) throws DatabaseAccessException{
		
	    
		String query = "SELECT r.id, r.titolo, r.descrizione, r.punteggio, r.id_cliente, r.id_tasker, r.created_at, " +
                 "u.nome AS cliente_nome, u.cognome AS cliente_cognome " +
                 "FROM recensione r " +
                 "INNER JOIN utente u ON r.id_cliente = u.id " +
                 "WHERE " + parentId + "=? " + orderBy + " LIMIT ? , ?";
		
		List<Recensione> recensioni= null;
		
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	    	st.setLong(1, id);
	    	st.setInt(2, offset);
	    	st.setInt(3, maxLen);
	        
	        try (ResultSet rs = st.executeQuery()) {
	        	recensioni = new ArrayList<>();
	        	
	        	while(rs.next()) {
	        		recensioni.add(getRecensioneDataFromResultSet(rs));
	        	}
	        	
	        }
	        
	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return recensioni;

		
	}
	
	private Recensione getRecensioneDataFromResultSet( ResultSet rs ) throws SQLException {
		Recensione r = new Recensione();

	    r.setId(rs.getLong("id"));
	    r.setTitolo(rs.getString("titolo"));
	    r.setDescrizione(rs.getString("descrizione"));
	    r.setPunteggio(rs.getBigDecimal("punteggio"));

	    r.setIdCliente(rs.getLong("id_cliente"));
	    r.setIdTasker(rs.getLong("id_tasker"));

	    r.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

        r.setClienteNome(rs.getString("cliente_nome"));
        r.setClienteCognome(rs.getString("cliente_cognome"));
	    
	    return r;
	}


	@Override
	public int countByTaskerId(Long id) throws Exception {
		String query = "SELECT COUNT(*) FROM recensione WHERE id_tasker = ?";


	    try (
	        Connection c = ds.getConnection();
	        PreparedStatement st = c.prepareStatement(query)
	    ) {

	        st.setLong(1, id);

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
	public int countByClientId(Long id) throws Exception {
		String query = "SELECT COUNT(*) FROM recensione WHERE id_cliente = ?";


	    try (
	        Connection c = ds.getConnection();
	        PreparedStatement st = c.prepareStatement(query)
	    ) {

	        st.setLong(1, id);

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
