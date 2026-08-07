package com.aja.bank.main.exception;

public class AccountNotFoundException extends RuntimeException{

	private static final long serialVersionUID = 3692383964847126013L;

	public AccountNotFoundException(String message) {
		super(message);
		
	}
	
	

}
