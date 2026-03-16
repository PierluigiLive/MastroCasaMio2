package org.elis.mastrocasa.dao.exception;

import org.elis.mastrocasa.enums.ErrorType;

public class NotFoundException extends Exception {
	private ErrorType errorEnum;

	public NotFoundException() {
		super(ErrorType.NOT_FOUND_EXCEPTION.getMsg());
		errorEnum = ErrorType.NOT_FOUND_EXCEPTION;
	}
	
	public ErrorType getErrorEnum() {
		return errorEnum;
	}

}
 	


