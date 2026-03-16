package org.elis.mastrocasa.dao.exception;

import org.elis.mastrocasa.enums.ErrorType;

public class TelephoneAlreadyExistsException extends Exception {
	private ErrorType errorEnum;

	public TelephoneAlreadyExistsException() {
		super(ErrorType.ALREADY_EXISTS_EXCEPTION.getMsg());
		errorEnum = ErrorType.ALREADY_EXISTS_EXCEPTION;
	}
	
	public ErrorType getErrorEnum() {
		return errorEnum;
	}

}
