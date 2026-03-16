package org.elis.mastrocasa.utility;

import java.util.Properties;

import javax.sql.DataSource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DataSourceConfig {
	private static DataSource dataSource;

	static{
		
		Properties properties = new Properties();
		
		properties.setProperty("dataSourceClassName", "com.mysql.cj.jdbc.MysqlDataSource");
		properties.setProperty("dataSource.user", "root");
		properties.setProperty("dataSource.password", "root");
		properties.setProperty("dataSource.databaseName", "MastroCasa");
		properties.setProperty("dataSource.serverName", "localhost");
		
		properties.setProperty("dataSource.portNumber", "3306");
		properties.setProperty("dataSource.autoReconnect", "true");

		properties.setProperty("maximumPoolSize", "10");
		properties.setProperty("minimumIdle", "5");
		properties.setProperty("idleTimeout", "300000");
		properties.setProperty("connectionTimeout", "20000");
		
		HikariConfig hikariConfig = new HikariConfig(properties);
		dataSource = new HikariDataSource(hikariConfig);
		
		
	}

	public static DataSource getDataSource() {
		return dataSource;
	}
	
	
	
}