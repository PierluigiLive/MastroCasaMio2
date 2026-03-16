package org.elis.mastrocasa.dao.exception;

import org.elis.mastrocasa.enums.ErrorType;

public class CapNotFoundException extends Exception {
	private ErrorType errorEnum;

	public CapNotFoundException() {
		super(ErrorType.NOT_FOUND_EXCEPTION.getMsg());
		errorEnum = ErrorType.NOT_FOUND_EXCEPTION;
	}
	
	public ErrorType getErrorEnum() {
		return errorEnum;
	}

}
 	