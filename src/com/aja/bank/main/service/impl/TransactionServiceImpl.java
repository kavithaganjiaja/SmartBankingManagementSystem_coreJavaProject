package com.aja.bank.main.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import com.aja.bank.main.auth.Session;
import com.aja.bank.main.enums.MinimumBalanceViolationException;
import com.aja.bank.main.enums.TransactionStatus;
import com.aja.bank.main.enums.TransactionType;
import com.aja.bank.main.exception.AccountNotFoundException;
import com.aja.bank.main.exception.InsufficientBalanceException;
import com.aja.bank.main.exception.InvalidTransactionException;
import com.aja.bank.main.exception.TransactionNotFoundException;
import com.aja.bank.main.model.Account;
import com.aja.bank.main.model.Customer;
import com.aja.bank.main.model.Transaction;
import com.aja.bank.main.repository.AccountRepository;
import com.aja.bank.main.repository.TransactionRepository;
import com.aja.bank.main.service.AuditService;
import com.aja.bank.main.service.TransactionService;
import com.aja.bank.main.thread.AuditExecutor;
import com.aja.bank.main.thread.AuditTask;
import com.aja.bank.main.util.AccountStatusValidator;
import com.aja.bank.main.util.BankConstants;
import com.aja.bank.main.util.IdGeneration;

public class TransactionServiceImpl implements TransactionService {
	private final AccountRepository accountRepository;
	private final TransactionRepository transactionRepository;
	private final AuditService auditService;

	public TransactionServiceImpl(AccountRepository accountRepository, TransactionRepository transactionRepository,AuditService auditService) {
		this.accountRepository = accountRepository;
		this.transactionRepository = transactionRepository;
		this.auditService=auditService;
	}

	private Account getAccountOrThrow(long accountNumber) {

		Account account = accountRepository.findById(accountNumber);

		if (account == null) {
			throw new AccountNotFoundException("Account Number " + accountNumber + " not found.");
		}

		return account;
	}

	@Override
	public boolean deposit(long accountNumber, double amount) {

		validateAmount(amount);
		Account account = getAccountOrThrow(accountNumber);
		synchronized (account) {

		AccountStatusValidator.validateActive(account);
		
		validateDailyDepositLimit(
	            accountNumber,
	            amount
	    );


		account.setBalance(account.getBalance() + amount);

		saveTransaction(accountNumber,
		        amount,
		        account.getBalance(),
		        TransactionType.DEPOSIT,
		        null,
		        "Cash Deposit",
		        "CUSTOMER",
		        IdGeneration.generateReferenceNumber("DEP"));
		
		AuditExecutor.execute(

		        new AuditTask(auditService,
		        Session.getLoggedInCustomer().getCustomerName(),
		        "CUSTOMER",
		        "DEPOSIT",
		        "Deposited ₹" + amount + " into Account " + accountNumber)
		        );


		return true;
		}
	}

	@Override
	public boolean withdraw(long accountNumber, double amount) {

		validateAmount(amount);

		Account account = getAccountOrThrow(accountNumber);
		
		synchronized (account) {
		AccountStatusValidator.validateActive(account);
		
	    validateDailyWithdrawalLimit(
	            accountNumber,
	            amount
	    );


		validateWithdrawal(account, amount);


		account.setBalance(account.getBalance() - amount);

		saveTransaction(accountNumber,
		        amount,
		        account.getBalance(),
		        TransactionType.WITHDRAW,
		        null,
		        "Cash Withdrawal",
		        "CUSTOMER",
		        IdGeneration.generateReferenceNumber("WDR"));
		
		AuditExecutor.execute(

			    new AuditTask(auditService,
		        Session.getLoggedInCustomer().getCustomerName(),
		        "CUSTOMER",
		        "WITHDRAW",
		        "Withdrawn ₹" + amount + " from Account " + accountNumber)
			    );

		return true;

		}
	}

	@Override
	public boolean transfer(long fromAccount, long toAccount, double amount) {

		validateAmount(amount);

		Account sender = getAccountOrThrow(fromAccount);
		Account receiver = getAccountOrThrow(toAccount);
		
		synchronized(sender){
			synchronized(receiver){
	
		
		AccountStatusValidator.validateActive(sender);
		
		
		
		AccountStatusValidator.validateActive(receiver);
		String reference =
		        IdGeneration.generateReferenceNumber("TRF");

		if (fromAccount == toAccount) {
			throw new IllegalArgumentException("Source and destination accounts cannot be the same.");
		}

		if (sender.getBalance() < amount) {
			throw new InsufficientBalanceException("Insufficient Balance.");
		}
		validateDailyWithdrawalLimit(
		        fromAccount,
		        amount
		);

		validateWithdrawal(sender, amount);
		sender.setBalance(sender.getBalance() - amount);
		
		receiver.setBalance(receiver.getBalance() + amount);

		saveTransaction(fromAccount,
		        amount,
		        sender.getBalance(),
		        TransactionType.TRANSFER,
		        toAccount,
		        "Transfer to Account " + toAccount,
		        "CUSTOMER",
		        reference);

		saveTransaction(toAccount,
		        amount,
		        receiver.getBalance(),
		        TransactionType.TRANSFER,
		        fromAccount,
		        "Received from Account " + fromAccount,
		        "CUSTOMER",
		        reference);
		AuditExecutor.execute(

			    new AuditTask(auditService,
		        Session.getLoggedInCustomer().getCustomerName(),
		        "CUSTOMER",
		        "TRANSFER",
		        "Transferred ₹" + amount +
		        " from Account " + fromAccount +
		        " to Account " + toAccount)
			    );

		return true;
		}}

	}

	@Override
	public List<Transaction> getTransactionHistory(long accountNumber) {

		getAccountOrThrow(accountNumber);

		return transactionRepository.findByAccountNumber(accountNumber);

	}

	private void saveTransaction(long accountNumber, double amount,double balance,
	        						TransactionType type, Long targetAccountNumber, String description,
	        						String initiatedBy, String referenceNumber) {
		
		Account account = accountRepository.findById(accountNumber);

		Transaction transaction = new Transaction();
		transaction.setTransactionId(IdGeneration.generateTransactionId());

		transaction.setAccountNumber(accountNumber);

		transaction.setCustomerId(account.getCustomerId());

		transaction.setTransactionDate(LocalDateTime.now());

		transaction.setAmount(amount);

		transaction.setBalanceAfterTransaction(balance);

		transaction.setTransactionType(type);

		transaction.setTransactionStatus(TransactionStatus.SUCCESS);

		transaction.setReferenceNumber(referenceNumber);

		transaction.setTargetAccountNumber(targetAccountNumber);

		transaction.setDescription(description);

		transaction.setInitiatedBy(initiatedBy);
		
		boolean saved = transactionRepository.save(transaction);

		if (!saved) {
			throw new RuntimeException("Unable to save transaction.");
		}
	}

	private void validateAmount(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Amount must be greater than zero.");
		}
	}

	@Override
	public List<Transaction> getMiniStatement(long accountNumber) {

		getAccountOrThrow(accountNumber);

		List<Transaction> transactions = transactionRepository.findByAccountNumber(accountNumber);

		int size = transactions.size();

		if (size <= 5) {
			return transactions;
		}

		return transactions.subList(size - 5, size);

	}

	@Override
	public Transaction getTransaction(long transactionId) {

		Transaction transaction = transactionRepository.findByTransactionId(transactionId);

		if (transaction == null) {
			throw new RuntimeException("Transaction not found.");
		}

		Customer loggedInCustomer = Session.getLoggedInCustomer();

		// Only validate ownership if a customer is logged in.
		if (loggedInCustomer != null) {

			Account account = accountRepository.findById(transaction.getAccountNumber());

			if (account == null) {
				throw new AccountNotFoundException("Account not found.");
			}

			if (account.getCustomerId() != loggedInCustomer.getCustomerId()) {
				throw new SecurityException("Access denied. This transaction does not belong to you.");
			}
		}

		return transaction;
	}

	
	@Override
	public List<Transaction> getTransactionsByType(long accountNumber, TransactionType type) {

		getAccountOrThrow(accountNumber);

		return transactionRepository.findByAccountNumberAndType(accountNumber, type);

	}
	
	@Override
	public List<Transaction> getTransactionsByDate(LocalDate date) {
	    return transactionRepository.findByDate(date);
	}
	
	@Override
	public List<Transaction> getTransactionsByType(TransactionType type) {
	    return transactionRepository.findByType(type);
	}
	
	@Override
	public List<Transaction> getAllTransactions() {
	    return transactionRepository.findAll();
	}

	@Override
	public Transaction getTransactionById(long transactionId) {
	    Transaction transaction =
	            transactionRepository.findByTransactionId(transactionId);

	    if(transaction == null){
	        throw new TransactionNotFoundException(
	                "Transaction not found.");
	    }

	    return transaction;

	}

	@Override
	public List<Transaction> getTransactionsByAccount(long accountNumber) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public long getTransactionCount() {
		return transactionRepository.count();

	}

	@Override
	public double getTotalDeposits() {
		return transactionRepository.getTotalDeposits();

	}

	@Override
	public double getTotalWithdrawals() {
		return transactionRepository.getTotalWithdrawals();

	}
	
	private void validateWithdrawal(Account account, double amount) {


	    if(amount <= 0) {

	        throw new MinimumBalanceViolationException(
	            "Withdrawal amount must be greater than zero"
	        );
	    }


	    if(amount > account.getBalance()) {

	        throw new MinimumBalanceViolationException(
	            "Insufficient balance"
	        );
	    }


	    double remainingBalance =
	            account.getBalance() - amount;



	    if(remainingBalance < getMinimumBalance(account)) {


	        throw new MinimumBalanceViolationException(
	            "Minimum balance requirement failed. "
	            + "Maintain minimum balance of "
	            + getMinimumBalance(account)
	        );
	    }

	}
	
	private double getMinimumBalance(Account account) {


	    switch(account.getAccountType()) {


	        case SAVINGS:
	            return BankConstants.MINIMUM_SAVINGS_BALANCE;


	        case CURRENT:
	            return BankConstants.MINIMUM_CURRENT_BALANCE;


	        case SALARY:
	            return 0;


	        default:
	            throw new IllegalArgumentException(
	                "Invalid account type"
	            );
	    }
	}
	
	private void validateDailyWithdrawalLimit(
	        long accountNumber,
	        double amount) {


	    double todayWithdrawal =
	            transactionRepository
	            .getTodayWithdrawalAmount(accountNumber);


	    if(todayWithdrawal + amount >
	            BankConstants.DAILY_WITHDRAW_LIMIT) {


	        throw new InvalidTransactionException(
	            "Daily withdrawal limit exceeded. "
	            + "Maximum allowed withdrawal is "
	            + BankConstants.DAILY_WITHDRAW_LIMIT
	        );

	    }

	}
	
	private void validateDailyDepositLimit(
	        long accountNumber,
	        double amount) {


	    double todayDeposit =
	            transactionRepository
	            .getTodayDepositAmount(accountNumber);



	    if(todayDeposit + amount >
	            BankConstants.DAILY_DEPOSIT_LIMIT) {


	        throw new InvalidTransactionException(
	            "Daily deposit limit exceeded. "
	            + "Maximum allowed deposit is "
	            + BankConstants.DAILY_DEPOSIT_LIMIT
	        );

	    }

	}

}
