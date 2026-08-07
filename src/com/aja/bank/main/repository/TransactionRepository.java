package com.aja.bank.main.repository;

import java.time.LocalDate;
import java.util.List;

import com.aja.bank.main.enums.TransactionType;
import com.aja.bank.main.model.Transaction;

public interface TransactionRepository {

	boolean save(Transaction transaction);

	Transaction findById(long transactionId);

	List<Transaction> findAll();

	List<Transaction> findByAccountNumber(long accountNumber);
	
	Transaction findByTransactionId(long transactionId);
	
	List<Transaction> findByAccountNumberAndType(long accountNumber,TransactionType type);
	
	List<Transaction> findByType(TransactionType type);

	List<Transaction> findByDate(LocalDate date);
	
	long count();

	double getTotalDeposits();

	double getTotalWithdrawals();
	
	double getTodayWithdrawalAmount(long accountNumber);


    double getTodayDepositAmount(long accountNumber);

	

}
