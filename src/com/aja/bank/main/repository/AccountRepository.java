package com.aja.bank.main.repository;

import java.util.List;

import com.aja.bank.main.enums.AccountStatus;
import com.aja.bank.main.enums.AccountType;
import com.aja.bank.main.model.Account;

public interface AccountRepository {
	
	boolean save(Account account);
	
	Account findById(long accountNumber);
	
	List<Account> findAll();
	
	boolean delete(long accountNumber);
	
	boolean existsById(long accountNumber);
	
	List<Account> findByCustomerId(long customerId);
	
	long count();

	long countByStatus(AccountStatus status);

	double getTotalBalance();
	
	boolean existsByCustomerIdAndAccountType(long customerId,AccountType accountType);
	
	

}
