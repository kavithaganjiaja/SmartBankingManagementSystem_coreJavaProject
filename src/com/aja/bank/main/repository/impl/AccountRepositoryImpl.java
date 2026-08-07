package com.aja.bank.main.repository.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.aja.bank.main.enums.AccountStatus;
import com.aja.bank.main.enums.AccountType;
import com.aja.bank.main.model.Account;
import com.aja.bank.main.repository.AccountRepository;

public class AccountRepositoryImpl implements AccountRepository {

	private final Map<Long, Account> accounts = new HashMap<>();

	public boolean save(Account account) {

		if (accounts.containsKey(account.getAccountNumber())) {
			return false;
		}

		accounts.put(account.getAccountNumber(), account);
		return true;
	};

	@Override
	public Account findById(long accountNumber) {

		return accounts.get(accountNumber);

	}

	@Override
	public List<Account> findAll() {

		return new ArrayList<>(accounts.values());

	}

	@Override
	public boolean delete(long accountNumber) {

		if (!existsById(accountNumber)) {
			return false;
		}
		return accounts.remove(accountNumber) != null;
	}

	@Override
	public boolean existsById(long accountNumber) {

		return accounts.containsKey(accountNumber);
	}

	@Override
	public List<Account> findByCustomerId(long customerId) {

		List<Account> customerAccounts = new ArrayList<>();

		for (Account account : accounts.values()) {

			if (account.getCustomerId() == customerId) {
				customerAccounts.add(account);
			}

		}

		return customerAccounts;

	}

	@Override
	public long count() {
		return accounts.size();
	}

	@Override
	public long countByStatus(AccountStatus status) {

		long count = 0;

		for (Account account : accounts.values()) {

			if (account.getAccountStatus() == status) {
				count++;
			}
		}

		return count;
	}

	@Override
	public double getTotalBalance() {

		double total = 0;

		for (Account account : accounts.values()) {

			total += account.getBalance();
		}

		return total;
	}

	@Override
	public boolean existsByCustomerIdAndAccountType(long customerId, AccountType accountType) {
		
		for (Account account : accounts.values()) {

	        if (account.getCustomerId() == customerId &&
	            account.getAccountType() == accountType) {

	            return true;
	        }
	    }

	    return false;

		
	}
}
