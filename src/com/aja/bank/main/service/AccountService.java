package com.aja.bank.main.service;

import java.util.List;

import com.aja.bank.main.model.Account;

public interface AccountService {
	
	boolean addAccount(Account account);
	
	Account getAccount(long accountNumber);
	
	List<Account> getAllAccounts();
	
	boolean deleteAccount(long accountNumber);
	
	List<Account> getAccountsByCustomerId(long customerId);
	
	boolean blockAccount(long accountNumber);

	boolean unblockAccount(long accountNumber);

	boolean closeAccount(long accountNumber);
	
	long getAccountCount();

	long getActiveAccountCount();

	long getBlockedAccountCount();

	long getClosedAccountCount();

	double getTotalBalance();


}
