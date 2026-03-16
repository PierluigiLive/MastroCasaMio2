package org.elis.mastrocasa.dao.jdbc;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.ProfessioneDao;
import org.elis.mastrocasa.dao.exception.AlreadyExistsException;
import org.elis.mastrocasa.dao.exception.DatabaseAccessException;
import org.elis.mastrocasa.dao.exception.FormatException;
import org.elis.mastrocasa.dao.exception.NotFoundException;
import org.elis.mastrocasa.model.Professione;

public class JdbcProfessioneDao implements ProfessioneDao {
	private DataSource ds;

	
	public JdbcProfessioneDao(DataSource ds) {
		super();
		this.ds = ds;
	}


	@Override
	public Optional<Professione> findById(int id) throws DatabaseAccessException, Exception {
		String query = "SELECT id, nome, id_professione, id_immagine, tariffa_oraria_suggerita FROM professione WHERE id=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setInt(1, id);
	        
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


	@Override
	public Optional<Professione> findByName(String name) throws Exception {
		String query = "SELECT id, nome, id_professione, id_immagine, tariffa_oraria_suggerita FROM professione WHERE nome=?";
	    
	    try (Connection c = ds.getConnection(); 
	         PreparedStatement st = c.prepareStatement(query)) {
	        
	        st.setString(1, name);
	        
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


	@Override
	public List<Professione> findAllProfessioni(int offset, int maxLen) throws Exception {
		String query = "SELECT id, nome, id_professione, id_immagine, tariffa_oraria_suggerita FROM professione LIMIT ?, ?";
	    
		List<Professione> professioni = new ArrayList<>();
		
	    try (Connection c = ds.getConnection(); 
	        PreparedStatement st = c.prepareStatement(query)) {

	    	st.setInt(1, offset);
	    	st.setInt(2, maxLen);
	    	
	        try (ResultSet rs = st.executeQuery()) {
	        	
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
	public Integer insertProfessione(Professione professione) throws Exception {
		String query = "INSERT INTO professione(nome, id_professione, id_immagine, tariffa_oraria_suggerita) VALUES( ?,?,?,? )";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS) 
		){
			
			st.setString(1, professione.getNome());

	        if (professione.getIdProfessionePadre() != null) {
	            st.setInt(2, professione.getIdProfessionePadre());
	        } else {
	            st.setNull(2, java.sql.Types.TINYINT);
	        }

	        if (professione.getIdImmagine() != null) {
	            st.setLong(3, professione.getIdImmagine());
	        } else {
	            st.setNull(3, java.sql.Types.INTEGER);
	        }

	        if (professione.getTariffaOrariaSuggerita() != null) {
	            st.setBigDecimal(4, professione.getTariffaOrariaSuggerita());
	        } else {
	            st.setNull(4, java.sql.Types.DECIMAL);
	        }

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
	public void deleteProfessioneById(int id) throws Exception {
		String query = "DELETE FROM professione WHERE id=?";
		
		try( 
			Connection c = ds.getConnection(); 
			PreparedStatement st = c.prepareStatement(query) 
		){
			
			st.setInt(1, id);
			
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
	
	private Professione getProfessioneDataFromResultSet( ResultSet rs ) throws SQLException{
		Professione professione = new Professione();
		
		professione.setId  (rs.getInt("id"));
		professione.setNome(rs.getString("nome"));
		professione.setIdProfessionePadre(rs.getInt("id_professione"));
		professione.setIdImmagine(rs.getLong("id_immagine"));
		professione.setTariffaOrariaSuggerita( rs.getBigDecimal("tariffa_oraria_suggerita"));
		
		return professione;
	}


	@Override
	public List<Professione> findWholeProfessioniTree() throws Exception {
		String query ="SELECT p.id AS padre_id, p.nome AS padre_nome, p.id_immagine AS padre_img, c.id AS figlio_id, c.nome AS figlio_nome, c.tariffa_oraria_suggerita AS figlio_tariffa_suggerita FROM professione p LEFT JOIN professione c ON c.id_professione = p.id WHERE p.id_professione IS NULL ORDER BY p.nome, c.nome";
	    
		List<Professione> professioni = new ArrayList<>();
		
	    try (Connection c = ds.getConnection(); 
	        PreparedStatement st = c.prepareStatement(query)) {

	    	
	        try (ResultSet rs = st.executeQuery()) {
	        	Map<Integer, Professione> professioniMap = new HashMap<>();
	        	int lastFather = -1;
	        	
	        	while(rs.next()) {
	        		
	        		int idPadre = rs.getInt("padre_id");
	        		
	        		if( idPadre != lastFather ){
	        			Professione father = new Professione();
	        			father.setId(idPadre);
	        			father.setNome(rs.getString("padre_nome"));
	        			father.setIdImmagine(rs.getLong("padre_img"));
	        			
	        			professioniMap.put(idPadre, father);
	        			
	        			lastFather = idPadre;
	        		}
	        		
	        		Professione child = new Professione();
	        		
	        		child.setIdProfessionePadre(idPadre);
	        		child.setId(rs.getInt("figlio_id"));
	        		child.setNome(rs.getString("figlio_nome"));
	        		child.setTariffaOrariaSuggerita(rs.getBigDecimal("figlio_tariffa_suggerita"));
	        		
	        		professioniMap.get(idPadre).aggiungiSottoProfessione(child);
	        		
	        	}
	        	
	        	professioni = new ArrayList<>(professioniMap.values());
	        	
	        }
	        

	    } catch (SQLException e) {
	        throw new DatabaseAccessException();
	    }
	    
	    return professioni;
	}

	
}
