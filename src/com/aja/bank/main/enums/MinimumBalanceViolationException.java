package com.aja.bank.main.enums;

public class MinimumBalanceViolationException extends RuntimeException {

	private static final long serialVersionUID = -9097844340239361505L;

	public MinimumBalanceViolationException(String message) {
        super(message);
    }
}
