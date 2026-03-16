package org.elis.mastrocasa.dao.exception;

import java.util.List;

import org.elis.mastrocasa.enums.ErrorType;

public class FormatException extends Exception {
	private ErrorType errorEnum;

	
	
	public FormatException() {
		super(ErrorType.FORMAT_EXCEPTION.getMsg());
		errorEnum = ErrorType.FORMAT_EXCEPTION;
	}
	
	public ErrorType getErrorEnum() {
		return errorEnum;
	}

}
