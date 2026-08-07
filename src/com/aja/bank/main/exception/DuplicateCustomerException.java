package com.aja.bank.main.exception;

public class DuplicateCustomerException extends RuntimeException{

	private static final long serialVersionUID = 2001640934356685852L;

	public DuplicateCustomerException(String message) {
		super(message);
		
	}

}
