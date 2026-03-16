package org.elis.mastrocasa.dao.jdbc;

import javax.sql.DataSource;

import org.elis.mastrocasa.dao.definition.CittaDao;
import org.elis.mastrocasa.dao.definition.DaoFactory;
import org.elis.mastrocasa.dao.definition.IndirizzoDao;
import org.elis.mastrocasa.dao.definition.ModelCardTaskerDataDao;
import org.elis.mastrocasa.dao.definition.PreferitiDao;
import org.elis.mastrocasa.dao.definition.ProfessioneDao;
import org.elis.mastrocasa.dao.definition.ProfessioneUtenteDao;
import org.elis.mastrocasa.dao.definition.RecensioneDao;
import org.elis.mastrocasa.dao.definition.TaskDao;
import org.elis.mastrocasa.dao.definition.UtenteDao;
import org.elis.mastrocasa.dao.definition.VeicoloDao;
import org.elis.mastrocasa.dao.definition.VeicoloUtenteDao;
import org.elis.mastrocasa.utility.DataSourceConfig;

public class JdbcDaoFactory extends DaoFactory {

	private JdbcUtenteDao 				jdbcUtenteDao;
	private JdbcCittaDao 				jdbcCittaDao;
	private JdbcIndirizzoDao 			jdbcIndirizzoDao;
	private JdbcModelCardTaskerDataDao 	jdbcModelCardTaskerDataDao;
	private JdbcPreferitiDao 			jdbcPreferitiDao;
	private JdbcProfessioneDao 			jdbcProfessioneDao;
	private JdbcProfessioneUtenteDao 	jdbcProfessioneUtenteDao;
	private JdbcRecensioneDao 			jdbcRecensioneDao;
	private JdbcTaskDao 				jdbcTaskDao;
	private JdbcVeicoloDao 				jdbcVeicoloDao;
	private JdbcVeicoloUtenteDao 		jdbcVeicoloUtenteDao;
	
	
	public JdbcDaoFactory() {
		DataSource ds = DataSourceConfig.getDataSource();

		this.jdbcUtenteDao 				= new JdbcUtenteDao(ds);
		this.jdbcCittaDao				= new JdbcCittaDao(ds);
		this.jdbcIndirizzoDao 			= new JdbcIndirizzoDao(ds);
		this.jdbcModelCardTaskerDataDao = new JdbcModelCardTaskerDataDao(ds);
		this.jdbcPreferitiDao 			= new JdbcPreferitiDao(ds);
		this.jdbcProfessioneDao 		= new JdbcProfessioneDao(ds);
		this.jdbcProfessioneUtenteDao 	= new JdbcProfessioneUtenteDao(ds);
		this.jdbcRecensioneDao 			= new JdbcRecensioneDao(ds);
		this.jdbcTaskDao 				= new JdbcTaskDao(ds);
		this.jdbcVeicoloDao				= new JdbcVeicoloDao(ds);
		this.jdbcVeicoloUtenteDao		= new JdbcVeicoloUtenteDao(ds);
	}

	@Override
	public UtenteDao getUtenteDao() {
		return jdbcUtenteDao;
	}

	@Override
	public CittaDao getCittaDao() {
		return jdbcCittaDao;
	}

	@Override
	public IndirizzoDao getIndirizzoDao() {
		return jdbcIndirizzoDao;
	}

	@Override
	public ModelCardTaskerDataDao getModelCardTaskerDataDao() {
		return jdbcModelCardTaskerDataDao;
	}

	@Override
	public PreferitiDao getPreferitiDao() {
		return jdbcPreferitiDao;
	}

	@Override
	public ProfessioneDao getProfessioneDao() {
		return jdbcProfessioneDao;
	}

	@Override
	public ProfessioneUtenteDao getProfessioneUtenteDao() {
		return jdbcProfessioneUtenteDao;
	}

	@Override
	public RecensioneDao getRecensioneDao() {
		return jdbcRecensioneDao;
	}

	@Override
	public TaskDao getTaskDao() {
		return jdbcTaskDao;
	}

	@Override
	public VeicoloDao getVeicoloDao() {
		return jdbcVeicoloDao;
	}

	@Override
	public VeicoloUtenteDao getVeicoloUtenteDao() {
		return jdbcVeicoloUtenteDao;
	}

}
