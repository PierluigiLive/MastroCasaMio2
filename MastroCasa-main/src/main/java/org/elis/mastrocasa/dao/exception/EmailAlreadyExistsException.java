package org.elis.mastrocasa.dao.exception;

import org.elis.mastrocasa.enums.ErrorType;

public class EmailAlreadyExistsException extends Exception {
	private ErrorType errorEnum;

	public EmailAlreadyExistsException() {
		super(ErrorType.ALREADY_EXISTS_EXCEPTION.getMsg());
		errorEnum = ErrorType.ALREADY_EXISTS_EXCEPTION;
	}
	
	public ErrorType getErrorEnum() {
		return errorEnum;
	}

}
