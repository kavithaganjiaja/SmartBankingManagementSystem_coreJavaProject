package com.aja.bank.main.util;

public class IdGeneration {

	private static long transactionId = 1000;
	private static long customerId = 2000;
	private static long accountNumber = 100000;
	private static long referenceId = 5000;
	private static long auditId=600;

	private IdGeneration() {
		// Prevent object creation
	}

	public static String generateReferenceNumber(String prefix) {
		return prefix + (++referenceId);
	}

	public static long generateTransactionId() {
		return ++transactionId;
	}

	public static long generateCustomerId() {
		return ++customerId;
	}

	public static long generateAccountNumber() {
		return ++accountNumber;
	}
	public static long generateAuditId() {
		return ++auditId;
	}

}
