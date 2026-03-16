package org.elis.mastrocasa.dao.jdbc;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.TaskDao;
import org.elis.mastrocasa.dao.exception.AlreadyExistsException;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.dao.exception.FormatException;
import org.elis.mastrocasa.dao.exception.NotFoundException;
import org.elis.mastrocasa.enums.StatoTask;
import org.elis.mastrocasa.model.Task;

public class JdbcTaskDao implements TaskDao{
	
	private DataSource ds;
	
	

	public JdbcTaskDao(DataSource ds) {
		super();
		this.ds = ds;
	}

	@Override
	public Long insertTask(Task task) throws Exception {
		String query = "INSERT INTO task(descrizione, data, orario_inizio, orario_fine, stato, id_cliente, id_tasker, id_professione, id_indirizzo) VALUES( ?,?,?,?,?,?,?,?,? )";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS) 
		){
			
			st.setString(1, task.getDescrizione());
			st.setDate(2, Date.valueOf(task.getData()));
			st.setTime(3, Time.valueOf(task.getOrarioInizio()));
			st.setTime(4, Time.valueOf(task.getOrarioFine()));
			st.setInt (5, task.getStato().ordinal());
			st.setLong(6, task.getIdCliente());
			st.setLong(7, task.getIdTasker());
			st.setInt(8, task.getIdProfessione());
			st.setLong(9, task.getIdIndirizzo());

	        st.executeUpdate();

	        try (ResultSet rs = st.getGeneratedKeys()) {
	            if (rs.next()) {
	                return rs.getLong(1);
	            }
	        }

	        return null;
	     }
	}

	@Override
	public Optional<Task> getTaskById(Long id) throws Exception {
		String query = "SELECT id, created_at, descrizione, data, orario_inizio, orario_fine, stato, id_cliente, id_tasker, id_professione, id_indirizzo FROM task WHERE id=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setLong(1, id);
	        
	        try (ResultSet rs = st.executeQuery()) {
	            
	        	if (rs.next()) {
	        		Task task = getTaskDataFromResultSet(rs);
	        	    
	        		return Optional.of(task);
	        	}
	        }
	        
	        return Optional.empty();

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	}

	@Override
	public List<Task> getAllByClienteId(Long idCliente, int offset, int maxLen) throws Exception {
		String query = "SELECT id, created_at, descrizione, data, orario_inizio, orario_fine, stato, id_cliente, id_tasker, id_professione, id_indirizzo FROM task WHERE id_cliente=? ORDER BY data DESC, orario_inizio ASC LIMIT ? , ?";
	    
		List<Task> task = null;
		
	    try (Connection c = ds.getConnection(); 
	        PreparedStatement st = c.prepareStatement(query)) {

	    	st.setLong(1, idCliente);
	    	st.setInt(2, offset);
	    	st.setInt(3, maxLen);
	    	
	        try (ResultSet rs = st.executeQuery()) {
	        	task = new ArrayList<>();
	        	
	        	while(rs.next()) {
	        		task.add(getTaskDataFromResultSet(rs));
	        	}
	        }
	        

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return task;
	}

	@Override
	public List<Task> getAllByTaskerID(Long idTasker, int offset, int maxLen) throws Exception {
		String query = "SELECT id, created_at, descrizione, data, orario_inizio, orario_fine, stato, id_cliente, id_tasker, id_professione, id_indirizzo FROM task WHERE id_tasker=? ORDER BY data DESC, orario_inizio ASC LIMIT ? , ?";
	    
		List<Task> task = null;
		
	    try (Connection c = ds.getConnection(); 
	        PreparedStatement st = c.prepareStatement(query)) {

	    	st.setLong(1, idTasker);
	    	st.setInt(2, offset);
	    	st.setInt(3, maxLen);
	    	
	        try (ResultSet rs = st.executeQuery()) {
	        	task = new ArrayList<>();
	        	
	        	while(rs.next()) {
	        		task.add(getTaskDataFromResultSet(rs));
	        	}
	        }
	        

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return task;
	}

	@Override
	public List<Task> getAllByClientIdAndStatoTask(Long id, StatoTask statoTask, int offset, int maxLen) throws Exception {
		String query = "SELECT id, created_at, descrizione, data, orario_inizio, orario_fine, stato, id_cliente, id_tasker, id_professione, id_indirizzo FROM task WHERE id=? AND stato=? ORDER BY data DESC, orario_inizio ASC LIMIT ? , ?";
	    
		List<Task> task = null;
		
	    try (Connection c = ds.getConnection(); 
	        PreparedStatement st = c.prepareStatement(query)) {

	    	st.setLong(1, id);
	    	st.setInt(2, statoTask.ordinal());
	    	st.setInt(3, offset);
	    	st.setInt(4, maxLen);
	    	
	        try (ResultSet rs = st.executeQuery()) {
	        	task = new ArrayList<>();
	        	
	        	while(rs.next()) {
	        		task.add(getTaskDataFromResultSet(rs));
	        	}
	        }
	        

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return task;
	}

	@Override
	public List<Task> getAllByClientIdAndDate(Long id, LocalDate data, int offset, int maxLen) throws Exception {
		String query = "SELECT id, created_at, descrizione, data, orario_inizio, orario_fine, stato, id_cliente, id_tasker, id_professione, id_indirizzo FROM task WHERE id=? AND data=? ORDER BY orario_inizio ASC LIMIT ? , ?";
	    
		List<Task> task = null;
		
	    try (Connection c = ds.getConnection(); 
	        PreparedStatement st = c.prepareStatement(query)) {

	    	st.setLong(1, id);
	    	st.setDate(2, Date.valueOf(data) );
	    	st.setInt(3, offset);
	    	st.setInt(4, maxLen);
	    	
	        try (ResultSet rs = st.executeQuery()) {
	        	task = new ArrayList<>();
	        	
	        	while(rs.next()) {
	        		task.add(getTaskDataFromResultSet(rs));
	        	}
	        }
	        

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return task;
	}

	@Override
	public void updateStatoTaskByid(Long id, StatoTask statoTask) throws Exception {
		String query = "UPDATE task SET stato=? WHERE id=?";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query) 
		){
			
			st.setInt(1, statoTask.ordinal());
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
	public void deleteTask(Long id) throws Exception {
		String query = "DELETE FROM task WHERE id=?";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query) 
		){
			
			st.setLong(1, id);
			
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
	
	
	private Task getTaskDataFromResultSet(ResultSet rs) throws SQLException {

		    Task t = new Task();

		    t.setId(rs.getLong("id"));

		    Timestamp created = rs.getTimestamp("created_at");
		    if (created != null) {
		        t.setCreatedAt(created.toLocalDateTime());
		    }

		    t.setDescrizione(rs.getString("descrizione"));

		    Date data = rs.getDate("data");
		    if (data != null) {
		        t.setData(data.toLocalDate());
		    }

		    Time inizio = rs.getTime("orario_inizio");
		    if (inizio != null) {
		        t.setOrarioInizio(inizio.toLocalTime());
		    }

		    Time fine = rs.getTime("orario_fine");
		    if (fine != null) {
		        t.setOrarioFine(fine.toLocalTime());
		    }

		    t.setStato(StatoTask.fromInt(rs.getInt("stato")));
		    
		    t.setIdCliente(rs.getLong("id_cliente"));
		    t.setIdTasker(rs.getLong("id_tasker"));
		    t.setIdProfessione(rs.getInt("id_professione"));
		    t.setIdIndirizzo(rs.getLong("id_indirizzo"));

		    return t;
	}

	@Override
	public int getCountByClientId(Long idClient) throws DatabaseAccessException {

	    String query = "SELECT COUNT(*) FROM task WHERE id_cliente = ?";

	    try (
	        Connection c = ds.getConnection();
	        PreparedStatement st = c.prepareStatement(query)
	    ) {

	        st.setLong(1, idClient);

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
	public int getCountByTaskerId(Long idTasker) throws DatabaseAccessException {

	    String query = "SELECT COUNT(*) FROM task WHERE id_tasker = ?";

	    try (
	        Connection c = ds.getConnection();
	        PreparedStatement st = c.prepareStatement(query)
	    ) {

	        st.setLong(1, idTasker);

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
	public int countCompletedByTaskerId(Long idTasker) throws DatabaseAccessException {
	    String query = "SELECT COUNT(*) FROM task WHERE id_tasker = ? AND stato = ?";

	    try (Connection c = ds.getConnection();
	         PreparedStatement st = c.prepareStatement(query)) {

	        st.setLong(1, idTasker);
	        st.setInt(2, StatoTask.COMPLETATA.ordinal()); 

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
