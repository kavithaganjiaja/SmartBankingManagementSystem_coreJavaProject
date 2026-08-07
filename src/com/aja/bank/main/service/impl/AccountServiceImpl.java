package com.aja.bank.main.service.impl;

import java.util.List;

import com.aja.bank.main.enums.AccountStatus;
import com.aja.bank.main.exception.AccountNotFoundException;
import com.aja.bank.main.exception.CustomerNotFoundException;
import com.aja.bank.main.exception.DuplicateAccountException;
import com.aja.bank.main.model.Account;
import com.aja.bank.main.repository.AccountRepository;
import com.aja.bank.main.repository.CustomerRepository;
import com.aja.bank.main.service.AccountService;
import com.aja.bank.main.util.AccountValidator;


public class AccountServiceImpl implements AccountService {
	private final AccountRepository accountRepository;
	private final CustomerRepository customerRepository;
	

	public AccountServiceImpl(AccountRepository accountRepository, CustomerRepository customerRepository) {
		super();
		this.accountRepository = accountRepository;
		this.customerRepository = customerRepository;
	}

	
	@Override
	public boolean addAccount(Account account) {
		AccountValidator.validateAccount(account);
		if (!customerRepository.existsById(account.getCustomerId())) {
	        throw new CustomerNotFoundException(
	                "Customer with ID " + account.getCustomerId() + " was not found.");
	    }
		
		if (accountRepository.existsByCustomerIdAndAccountType(
		        account.getCustomerId(),
		        account.getAccountType())) {

		    throw new DuplicateAccountException(
		        account.getAccountType()
		        + " Account already exists for Customer ID "
		        + account.getCustomerId());
		}

		
		if (accountRepository.existsById(account.getAccountNumber())) {

			throw new DuplicateAccountException("Account number " + account.getAccountNumber() + " already exists.");

		}
		
		
		
			
		
		return accountRepository.save(account);
	}

	@Override
	public Account getAccount(long accountNumber) {
		
		validateAccountExists(accountNumber);

		return accountRepository.findById(accountNumber);
	}

	@Override
	public List<Account> getAllAccounts() {
		
		return accountRepository.findAll();
	}

	@Override
	public boolean deleteAccount(long accountNumber) {
		validateAccountExists(accountNumber);
		return accountRepository.delete(accountNumber);
	}

	private void validateAccountExists(long accountNumber) {

		if (!accountRepository.existsById(accountNumber)) {
			throw new AccountNotFoundException("Account Number " + accountNumber + " was not found.");
		}
		
		
	}
	@Override
	public List<Account> getAccountsByCustomerId(long customerId) {
		
		if (!customerRepository.existsById(customerId)) {
	        throw new CustomerNotFoundException(
	                "Customer with ID " + customerId + " was not found.");
	    }

		
		return accountRepository.findByCustomerId(customerId);

	}


	@Override
	public boolean blockAccount(long accountNumber) {
		Account account = getAccountOrThrow(accountNumber);

	    account.setAccountStatus(AccountStatus.BLOCKED);

	    return true;

	}


	@Override
	public boolean unblockAccount(long accountNumber) {
		Account account = getAccountOrThrow(accountNumber);

	   account.setAccountStatus(AccountStatus.ACTIVE);

	   return true; 

		
	}


	@Override
	public boolean closeAccount(long accountNumber) {
		Account account = getAccountOrThrow(accountNumber);

	    if (account.getBalance() != 0) {
	        throw new IllegalStateException(
	                "Account cannot be closed until balance becomes zero.");
	    }

	    account.setAccountStatus(AccountStatus.CLOSED);

	    return true;

	}
	
	private Account getAccountOrThrow(long accountNumber) {
	    Account account = accountRepository.findById(accountNumber);

	    if(account == null){
	        throw new AccountNotFoundException(
	            "Account Number " + accountNumber + " not found.");
	    }

	    return account;
	}


	@Override
	public long getAccountCount() {
	    return accountRepository.count();
	}

	@Override
	public long getActiveAccountCount() {
	    return accountRepository.countByStatus(AccountStatus.ACTIVE);
	}

	@Override
	public long getBlockedAccountCount() {
	    return accountRepository.countByStatus(AccountStatus.BLOCKED);
	}

	@Override
	public long getClosedAccountCount() {
	    return accountRepository.countByStatus(AccountStatus.CLOSED);
	}

	@Override
	public double getTotalBalance() {
	    return accountRepository.getTotalBalance();
	}

}
