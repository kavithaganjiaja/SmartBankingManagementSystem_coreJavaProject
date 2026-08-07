package com.aja.bank.main.service;

import java.time.LocalDate;
import java.util.List;

import com.aja.bank.main.enums.TransactionType;
import com.aja.bank.main.model.Transaction;

public interface TransactionService {

	boolean deposit(long accountNumber, double amount);

	boolean withdraw(long accountNumber, double amount);

	boolean transfer(long fromAccount, long toAccount, double amount);

	List<Transaction> getTransactionHistory(long accountNumber);
	
	List<Transaction> getMiniStatement(long accountNumber);
	
	Transaction getTransaction(long transactionId);
	
	List<Transaction> getTransactionsByType(long accountNumber,TransactionType type);
	
	List<Transaction> getAllTransactions();
	
	List<Transaction> getTransactionsByDate(LocalDate date);

	List<Transaction> getTransactionsByType(TransactionType type);
	
	Transaction getTransactionById(long transactionId);

	List<Transaction> getTransactionsByAccount(long accountNumber);
	
	long getTransactionCount();

	double getTotalDeposits();

	double getTotalWithdrawals();
	
		
}
