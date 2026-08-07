package com.aja.bank.main;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import com.aja.bank.main.enums.TransactionType;
import com.aja.bank.main.model.Transaction;
import com.aja.bank.main.service.TransactionService;
import com.aja.bank.main.thread.TransactionExecutor;
import com.aja.bank.main.thread.TransactionTask;
import com.aja.bank.main.util.InputUtil;

public class TransactionMenu {
	private final Scanner scanner;
	private final TransactionService transactionService;

	public TransactionMenu(TransactionService transactionService,Scanner scanner) {
		super();
		this.transactionService = transactionService;
		this.scanner=scanner;
	}

	public void start() {
		while (true) {

			displayMenu();
			int choice = InputUtil.readMenuChoice(scanner, 1, 8);
			switch (choice) {
			case 1:
				deposit();
				break;

			case 2:
				withdraw();
				break;

			case 3:
				transfer();
				break;

			case 4:
			    viewAllTransactions();

				break;
				
			case 5:
				searchByAccountNumber();
				break;
			case 6:
				searchByType();
				break;
			case 7:
				searchByDate();
				break;

			case 8:
				System.out.println("Returning to Main Menu...");
				return;

			default:
				System.out.println("Invalid Choice!, Please choose between 1 to 8");

			}// end of switch

		} // end of while
	}// end of start

	private void displayMenu() {
		System.out.println("************TRANSACTION SERVICES**************");
		System.out.println("             1. Deposit               ");
		System.out.println("             2. Withdraw               ");
		System.out.println("             3. Funds Transfer            ");
		System.out.println("             4. View All Transaction           ");		
		System.out.println("             5. Search by Account Number           ");
		System.out.println("             6. Search by Transaction Type           ");
		System.out.println("             7. Search by Date           ");			
		System.out.println("             8. Back To Menu         ");
		System.out.println("-----------------------------------------------");
		
		System.out.println("Enter your choice (1-8): ");
	}
	
	private void deposit() {
		long accountNumber = InputUtil.readAccountNumber(scanner,"Enter Account number");
		double amount = InputUtil.readAmount(scanner);
		try {
			TransactionExecutor.submit(new TransactionTask(
			                transactionService,
			                TransactionType.DEPOSIT,
			                accountNumber,
			                0,
			                amount)

			);

			System.out.println(
			        "Deposited successfull");
		} catch (RuntimeException e) {
			System.out.println(e.getMessage());
		}
	}
	private void withdraw() {
		long accountNumber = InputUtil.readAccountNumber(scanner,"Enter Account number");
		double amount = InputUtil.readAmount(scanner);
		try {
			TransactionExecutor.submit(new TransactionTask(
			                transactionService,
			                TransactionType.WITHDRAW,
			                accountNumber,
			                0,
			                amount)

			);
			System.out.println("Amount withdrawn successfully.");

		} catch (RuntimeException e) {

			System.out.println(e.getMessage());

		}
		
	}
	private void transfer() {
		
		long fromAccountNumber = InputUtil.readAccountNumber(scanner,"Enter From Account Number:");
		long toAccountNumber = InputUtil.readAccountNumber(scanner,"Enter To Account Number:");
		double amount = InputUtil.readAmount(scanner);
		try {
			TransactionExecutor.submit(new TransactionTask(
			                transactionService,
			               TransactionType.TRANSFER,
			                fromAccountNumber,
			                toAccountNumber,
			                amount)

			);
		 System.out.println("Amount transferred successfully.");

	    } catch(RuntimeException e) {

	        System.out.println(e.getMessage());

	    }
		
	}
	
	private void searchByAccountNumber() {

	    long accountNumber = InputUtil.readAccountNumber(scanner,"Enter Account Number:");

	    List<Transaction> transactions = transactionService.getTransactionHistory(accountNumber);

	    if (transactions.isEmpty()) {

	        System.out.println("No transactions found.");

	    } else {

	        transactions.forEach(System.out::println);
	    }
	}
	
	private void searchByType() {

	    System.out.println("Enter Transaction Type");
	    System.out.println("DEPOSIT / WITHDRAW / TRANSFER");

	    TransactionType type = TransactionType.valueOf(scanner.next().toUpperCase());

	    List<Transaction> transactions = transactionService.getTransactionsByType(type);

	    if (transactions.isEmpty()) {

	        System.out.println("No transactions found.");

	    } else {

	        transactions.forEach(System.out::println);
	    }
	}
	
	private void searchByDate() {
		
		while(true) {
		try {

	    System.out.print("Enter Date (yyyy-MM-dd): ");

	    LocalDate date = LocalDate.parse(scanner.next());

	    List<Transaction> transactions = transactionService.getTransactionsByDate(date);

	    if (transactions.isEmpty()) {

	        System.out.println("No transactions found.");

	    } else {

	        transactions.forEach(System.out::println);
	    }
	    break;
		}catch (DateTimeParseException e) {

	        System.out.println("Invalid date format. Use yyyy-MM-dd");

	    }
		}
	}

	private void viewAllTransactions() {

	    List<Transaction> transactions =
	            transactionService.getAllTransactions();

	    if (transactions.isEmpty()) {

	        System.out.println("No transactions found.");
	        return;
	    }

	    transactions.forEach(System.out::println);
	}
	
	
}
