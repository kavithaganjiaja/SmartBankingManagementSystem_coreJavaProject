package com.aja.bank.main.exception;

public class CustomerNotFoundException extends RuntimeException{

	private static final long serialVersionUID = 5456059016256583003L;

	public CustomerNotFoundException(String message) {
		super(message);
	}
	

}
