package org.elis.mastrocasa.dao.definition;

import org.elis.mastrocasa.dao.jdbc.JdbcDaoFactory;

public abstract class DaoFactory {

	protected DaoFactory(){}
	
	private static final DaoFactory INSTANCE;
	
	static {
		String FACTORY_IMPLEMENTATION = System.getenv("FACTORY_IMPLEMENTATION");
		
		INSTANCE = switch (FACTORY_IMPLEMENTATION) {
			case "JDBC" -> new JdbcDaoFactory();
			default     -> throw new IllegalStateException("Unexpected value: " + FACTORY_IMPLEMENTATION);
		};
	}
	
	
	public static DaoFactory getInstance(){
		return INSTANCE;
	}
	
	public abstract UtenteDao getUtenteDao();
	public abstract CittaDao getCittaDao();
	public abstract IndirizzoDao getIndirizzoDao();
	public abstract ModelCardTaskerDataDao getModelCardTaskerDataDao();
	public abstract PreferitiDao getPreferitiDao();
	public abstract ProfessioneDao getProfessioneDao();
	public abstract ProfessioneUtenteDao getProfessioneUtenteDao();
	public abstract RecensioneDao getRecensioneDao();
	public abstract TaskDao getTaskDao();
	public abstract VeicoloDao getVeicoloDao();
	public abstract VeicoloUtenteDao getVeicoloUtenteDao();
	
}
