package com.aja.bank.main.repository.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.time.LocalDate;

import com.aja.bank.main.enums.TransactionType;
import com.aja.bank.main.model.Transaction;
import com.aja.bank.main.repository.TransactionRepository;

public class TransactionRepositoryImpl implements TransactionRepository {

	private final Map<Long, Transaction> transactions = new ConcurrentHashMap<>();

	@Override
	public boolean save(Transaction transaction) {

		if (transactions.containsKey(transaction.getTransactionId())) {
			return false;
		}

		transactions.put(transaction.getTransactionId(), transaction);
		return true;
	}

	@Override
	public Transaction findById(long transactionId) {

		return transactions.get(transactionId);
	}

	@Override
	public List<Transaction> findAll() {

		return new ArrayList<>(transactions.values());
	}

	@Override
	public List<Transaction> findByAccountNumber(long accountNumber) {
		List<Transaction> accountTransactions = new ArrayList<>();
		for (Transaction transaction : transactions.values()) {
			if (transaction.getAccountNumber() == accountNumber) {
				accountTransactions.add(transaction);
			}
		}
		return accountTransactions;
	}

	@Override
	public Transaction findByTransactionId(long transactionId) {

		return transactions.get(transactionId);

	}

	@Override
	public List<Transaction> findByAccountNumberAndType(long accountNumber, TransactionType type) {
		List<Transaction> result = new ArrayList<>();

		for (Transaction transaction : transactions.values()) {

			if (transaction.getAccountNumber() == accountNumber && transaction.getTransactionType() == type) {

				result.add(transaction);
			}
		}

		return result;

	}

	@Override
	public List<Transaction> findByType(TransactionType type) {

		List<Transaction> result = new ArrayList<>();

		for (Transaction transaction : transactions.values()) {

			if (transaction.getTransactionType() == type) {
				result.add(transaction);
			}
		}

		return result;
	}

	@Override
	public List<Transaction> findByDate(LocalDate date) {

		List<Transaction> result = new ArrayList<>();

		for (Transaction transaction : transactions.values()) {

			if (transaction.getTransactionDate().toLocalDate().equals(date)) {

				result.add(transaction);
			}
		}

		return result;
	}

	@Override
	public long count() {
		return transactions.size();
	}

	@Override
	public double getTotalDeposits() {
		double total = 0;

		for (Transaction transaction : transactions.values()) {

			if (transaction.getTransactionType() == TransactionType.DEPOSIT) {
				total += transaction.getAmount();
			}
		}

		return total;

	}

	@Override
	public double getTotalWithdrawals() {
		double total = 0;

		for (Transaction transaction : transactions.values()) {

			if (transaction.getTransactionType() == TransactionType.WITHDRAW) {
				total += transaction.getAmount();
			}
		}

		return total;

	}

	@Override
	public double getTodayWithdrawalAmount(long accountNumber) {

		LocalDate today = LocalDate.now();

		return transactions.values().stream()
				.filter(t -> t.getAccountNumber() == accountNumber && t.getTransactionType() == TransactionType.WITHDRAW
						&& t.getTransactionDate().toLocalDate().equals(today))
				.mapToDouble(Transaction::getAmount).sum();

	}

	@Override
	public double getTodayDepositAmount(long accountNumber) {

		LocalDate today = LocalDate.now();

		return transactions.values().stream()
				.filter(t -> t.getAccountNumber() == accountNumber && t.getTransactionType() == TransactionType.DEPOSIT
						&& t.getTransactionDate().toLocalDate().equals(today))
				.mapToDouble(Transaction::getAmount).sum();

	}

}
