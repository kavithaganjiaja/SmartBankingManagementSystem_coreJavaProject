package com.aja.bank.main.util;

import com.aja.bank.main.enums.AccountStatus;
import com.aja.bank.main.model.Account;

public class AccountStatusValidator {
	private AccountStatusValidator() {
	}

	public static void validateActive(Account account) {

		if (account == null) {
			throw new IllegalArgumentException("Account not found.");
		}

		if (account.getAccountStatus() == AccountStatus.BLOCKED) {
			throw new IllegalStateException("This account is BLOCKED. Transaction is not allowed.");
		}

		if (account.getAccountStatus() == AccountStatus.CLOSED) {
			throw new IllegalStateException("This account is CLOSED. Transaction is not allowed.");
		}
	}

}
