package com.aja.bank.main;


import java.util.List;
import java.util.Scanner;

import com.aja.bank.main.auth.LoginService;
import com.aja.bank.main.auth.Session;
import com.aja.bank.main.enums.TransactionType;
import com.aja.bank.main.model.Account;
import com.aja.bank.main.model.Customer;
import com.aja.bank.main.model.Transaction;
import com.aja.bank.main.service.AccountService;
import com.aja.bank.main.service.TransactionService;
import com.aja.bank.main.util.InputUtil;

public class CustomerDashboard {
	private final Scanner scanner;
	private final TransactionService transactionService;
	private final AccountService accountService;
	private final LoginService loginService;

	public CustomerDashboard(TransactionService transactionService, AccountService accountService, 
								Scanner scanner,LoginService loginService) {

		this.transactionService = transactionService;
		this.accountService = accountService;
		this.scanner = scanner;
		this.loginService=loginService;
	}

	public void start() {
		Customer customer = Session.getLoggedInCustomer();
		System.out.println("=======================================");
		System.out.println("Welcome " + customer.getCustomerName());
		System.out.println("Customer ID: "+ customer.getCustomerId());
		System.out.println("=======================================");

		while (true) {

			displayMenu();

			int choice = InputUtil.readMenuChoice(scanner, 1, 9);
			switch (choice) {
			case 1:
				viewProfile();
				break;

			case 2:
				viewMyAccounts();

				break;

			case 3:
				deposit();
				break;

			case 4:
				withdraw();
				break;

			case 5:
				transfer();
				break;

			case 6:
				miniStatement();
				break;
			case 7:
				filterTransactions();
				break;
			case 8:
				changePassword();
				break;
			case 9:
				Session.logout();
				System.out.println("Logged out successfully.");
				return;

			default:
				System.out.println("Invalid service!");

			}// end of switch

		} // end of while
	}// end of start

	private void displayMenu() {
		System.out.println("************CUSTOMER DASHBOARD**************");
		System.out.println("             1. View My Profile               ");
		System.out.println("             2. View My Accounts               ");
		System.out.println("             3. Deposit                        ");
		System.out.println("             4. Withdraw                        ");
		System.out.println("             5. Fund Transfer                  ");
		System.out.println("             6. Mini Statement                 ");
		System.out.println("             7. Filter Transaction             ");
		System.out.println("             8. Change Password             ");
		System.out.println("             9. Logout                      ");

		System.out.println("-----------------------------------------------");

		System.out.println("Choose option:");
	}

	private void filterTransactions() {
		Account account = selectMyAccount();

		if (account == null) {
			return;
		}

		System.out.println();
		System.out.println("Choose Transaction Type");
		System.out.println("1. Deposit");
		System.out.println("2. Withdraw");
		System.out.println("3. Transfer");

		int choice = InputUtil.readMenuChoice(scanner, 1, 3);

		TransactionType type;

		switch (choice) {

		case 1:
			type = TransactionType.DEPOSIT;
			break;

		case 2:
			type = TransactionType.WITHDRAW;
			break;

		case 3:
			type = TransactionType.TRANSFER;
			break;

		default:
			System.out.println("Invalid choice.");
			return;
		}

		List<Transaction> transactions = transactionService.getTransactionsByType(account.getAccountNumber(), type);

		if (transactions.isEmpty()) {

			System.out.println("No transactions found.");

		} else {

			System.out.println();
			System.out.println("===== " + type + " Transactions =====");

			for (Transaction transaction : transactions) {

				printTransaction(transaction);

			}
			System.out.println("----------------------------------");
		}

	}

	private void viewProfile() {

		Customer customer = Session.getLoggedInCustomer();

		System.out.println();
		System.out.println("========== MY PROFILE ==========");
		System.out.println("Customer ID : " + customer.getCustomerId());
		System.out.println("Name        : " + customer.getCustomerName());
		System.out.println("DOB         : " + customer.getDateOfBirth());
		System.out.println("PAN Number  : " + customer.getPanNumber());
		System.out.println("Phone       : " + customer.getPhoneNumber());
		System.out.println("Address     : " + customer.getAddress());
		System.out.println("Username    : " + customer.getUsername());
		System.out.println("================================");
	}

	private void deposit() {
		Account account = selectMyAccount();

		if (account == null) {
			return;
		}

		long accountNumber = account.getAccountNumber();

		double amount = InputUtil.readAmount(scanner);

		try {
			transactionService.deposit(accountNumber, amount);
			System.out.println("Amount deposited successfully.");
		} catch (RuntimeException e) {
			System.out.println(e.getMessage());
		}
	}

	private void withdraw() {

		Account account = selectMyAccount();

		if (account == null) {
			return;
		}

		long accountNumber = account.getAccountNumber();

		double amount = InputUtil.readAmount(scanner);

		try {
			transactionService.withdraw(accountNumber, amount);
			System.out.println("Amount withdrawn successfully.");

		} catch (RuntimeException e) {

			System.out.println(e.getMessage());

		}

	}

	private void transfer() {

		Account fromAccount = selectMyAccount();

		if (fromAccount == null) {
			return;
		}

		long fromAccountNumber = fromAccount.getAccountNumber();

		long toAccountNumber = InputUtil.readAccountNumber(scanner, "Enter To Account Number:");

		double amount = InputUtil.readAmount(scanner);

		try {
			transactionService.transfer(fromAccountNumber, toAccountNumber, amount);

			System.out.println("Amount transferred successfully.");

		} catch (RuntimeException e) {

			System.out.println(e.getMessage());

		}

	}

	private void viewMyAccounts() {

		Customer customer = Session.getLoggedInCustomer();

		List<Account> accounts = accountService.getAccountsByCustomerId(customer.getCustomerId());

		if (accounts.isEmpty()) {

			System.out.println("No accounts found.");
			return;

		}

		System.out.println();
		System.out.println("=========== MY ACCOUNTS ===========");

		for (Account account : accounts) {

			System.out.println("------------------------------");
			System.out.println("Account No : " + account.getAccountNumber());
			System.out.println("Branch     : " + account.getBranch());
			System.out.println("IFSC Code  : " + account.getIfscCode());
			System.out.println("Type       : " + account.getAccountType());
			System.out.println("Status     : " + account.getAccountStatus());
			System.out.printf("Balance    : ₹%.2f%n", account.getBalance());
		}
		System.out.println("------------------------------");

	}

	/*
	 * private void viewTransactions() {
	 * 
	 * Account account = selectMyAccount();
	 * 
	 * if (account == null) { return; }
	 * 
	 * try {
	 * 
	 * List<Transaction> transactions =
	 * transactionService.getTransactionHistory(account.getAccountNumber());
	 * 
	 * if (transactions.isEmpty()) {
	 * 
	 * System.out.println("No Transactions found.");
	 * 
	 * } else {
	 * 
	 * System.out.println();
	 * System.out.println("========== TRANSACTION HISTORY ==========");
	 * 
	 * for (Transaction transaction : transactions) {
	 * 
	 * System.out.println("----------------------------------");
	 * System.out.println("Date       : " + transaction.getTransactionDate());
	 * System.out.println("Type       : " + transaction.getTransactionType());
	 * System.out.println("Amount     : ₹" + transaction.getAmount());
	 * System.out.println("Balance    : ₹" +
	 * transaction.getBalanceAfterTransaction()); System.out.println("Status     : "
	 * + transaction.getTransactionStatus());
	 * 
	 * }
	 * 
	 * System.out.println("----------------------------------");
	 * 
	 * }
	 * 
	 * } catch (RuntimeException e) {
	 * 
	 * System.out.println(e.getMessage());
	 * 
	 * } }
	 */

	private Account selectMyAccount() {

		Customer customer = Session.getLoggedInCustomer();

		List<Account> accounts = accountService.getAccountsByCustomerId(customer.getCustomerId());

		if (accounts.isEmpty()) {
			System.out.println("No accounts found.");
			return null;
		}

		System.out.println();
		System.out.println("Your Accounts");

		for (int i = 0; i < accounts.size(); i++) {

			Account account = accounts.get(i);

			System.out.println((i + 1) + ". " + account.getAccountNumber() + " - " + account.getAccountType());
		}

			System.out.print("Select Account : ");

			int choice = InputUtil.readMenuChoice(scanner,1,accounts.size());

			return accounts.get(choice-1);
			

			}

	

	private void miniStatement() {

		Account account = selectMyAccount();

		if (account == null) {
			return;
		}

		try {

			List<Transaction> transactions = transactionService.getMiniStatement(account.getAccountNumber());

			if (transactions.isEmpty()) {

				System.out.println("No Transactions found.");
				return;
			}

			System.out.println();
			System.out.println("========== MINI STATEMENT ==========");

			for (Transaction transaction : transactions) {

				printTransaction(transaction);

			}

			System.out.println("----------------------------------");

		} catch (RuntimeException e) {

			System.out.println(e.getMessage());

		}

	}

	/*
	 * private void searchTransaction() {
	 * 
	 * long transactionId = InputUtil.readTransactionId(scanner);
	 * 
	 * try {
	 * 
	 * Transaction transaction = transactionService.getTransaction(transactionId);
	 * 
	 * System.out.println();
	 * System.out.println("========== TRANSACTION ==========");
	 * 
	 * System.out.println("Transaction ID : " + transaction.getTransactionId());
	 * 
	 * System.out.println("Account Number : " + transaction.getAccountNumber());
	 * 
	 * System.out.println("Date           : " + transaction.getTransactionDate());
	 * 
	 * System.out.println("Type           : " + transaction.getTransactionType());
	 * 
	 * System.out.println("Amount         : ₹" + transaction.getAmount());
	 * 
	 * System.out.println("Balance        : ₹" +
	 * transaction.getBalanceAfterTransaction());
	 * 
	 * System.out.println("Status         : " + transaction.getTransactionStatus());
	 * 
	 * System.out.println("==============================");
	 * 
	 * } catch (RuntimeException e) {
	 * 
	 * System.out.println(e.getMessage());
	 * 
	 * }
	 * 
	 * }
	 */

	private void printTransaction(Transaction transaction) {

		System.out.println("----------------------------------");
		System.out.println("Transaction ID : " + transaction.getTransactionId());
		System.out.println("Date           : " + transaction.getTransactionDate());
		System.out.println("Type           : " + transaction.getTransactionType());
		System.out.println("Amount         : ₹" + transaction.getAmount());
		System.out.println("Balance        : ₹" + transaction.getBalanceAfterTransaction());
		System.out.println("Reference No   : " + transaction.getReferenceNumber());

		if (transaction.getTargetAccountNumber() != null) {
			System.out.println("Target Account : " + transaction.getTargetAccountNumber());
		}

		System.out.println("Description    : " + transaction.getDescription());
		System.out.println("Status         : " + transaction.getTransactionStatus());
		System.out.println("Initiated By   : " + transaction.getInitiatedBy());
		System.out.println("----------------------------------");
	}
	
	private void changePassword() {

	    Customer customer = Session.getLoggedInCustomer();

	    System.out.print("Enter Old Password : ");
	    String oldPassword = scanner.nextLine();

	    String newPassword = InputUtil.readPassword(scanner, "Enter New Password : ");

	    boolean changed = loginService.changePassword(
	            (int) customer.getCustomerId(),
	            oldPassword,
	            newPassword);

	    if(changed) {
	        System.out.println("Password changed successfully.");
	    }

	}
	
	

}
