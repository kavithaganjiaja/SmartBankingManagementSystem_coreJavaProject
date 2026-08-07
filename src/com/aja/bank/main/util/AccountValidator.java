package com.aja.bank.main.util;

import com.aja.bank.main.model.Account;

public class AccountValidator {

	public static void validateAccount(Account account) {

		if (account == null) {
			throw new IllegalArgumentException("Account cannot be null.");
		}

		if (account.getAccountNumber() == 0) {
			throw new IllegalArgumentException("Account number must be greater than zero.");
		}

		if (account.getAccountType() == null) {
			throw new IllegalArgumentException("Account Type must not be null ");
		}
		if (account.getAccountStatus() == null) {
			throw new IllegalArgumentException("Account Status must not be null.");
		}
		if (account.getBalance() < 0) {
			throw new IllegalArgumentException("Balance cannot be negative.");
		}

		validateOpeningBalance(account.getBalance());

	}

	public static void validateOpeningBalance(double balance) {

		if (balance < BankConstants.MINIMUM_OPENING_BALANCE) {

			throw new IllegalArgumentException(
					"Minimum opening balance should be " + BankConstants.MINIMUM_OPENING_BALANCE);
		}

	}

}
