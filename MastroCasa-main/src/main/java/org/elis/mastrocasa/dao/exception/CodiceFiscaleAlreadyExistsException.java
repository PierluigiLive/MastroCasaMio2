package org.elis.mastrocasa.dao.exception;

import org.elis.mastrocasa.enums.ErrorType;

public class CodiceFiscaleAlreadyExistsException extends Exception {
	private ErrorType errorEnum;

	public CodiceFiscaleAlreadyExistsException() {
		super(ErrorType.ALREADY_EXISTS_EXCEPTION.getMsg());
		errorEnum = ErrorType.ALREADY_EXISTS_EXCEPTION;
	}
	
	public ErrorType getErrorEnum() {
		return errorEnum;
	}

}
