package org.elis.mastrocasa.dao.exception;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import org.elis.mastrocasa.enums.ErrorType;
import org.elis.mastrocasa.model.Professione;

public class DatabaseAccessException extends Exception {
	private ErrorType errorEnum;
	
	public DatabaseAccessException() {
		super(ErrorType.DATABASE_ACCESS_EXCEPTION.getMsg());
		errorEnum = ErrorType.DATABASE_ACCESS_EXCEPTION;
	}

	public ErrorType getErrorEnum() {
		return errorEnum;
	}
}
