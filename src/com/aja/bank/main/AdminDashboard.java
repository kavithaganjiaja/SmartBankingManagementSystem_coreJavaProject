package com.aja.bank.main;

import java.util.Scanner;

import com.aja.bank.main.auth.Session;
import com.aja.bank.main.service.AccountService;
import com.aja.bank.main.service.CustomerService;
import com.aja.bank.main.service.TransactionService;
import com.aja.bank.main.util.InputUtil;

public class AdminDashboard {
	
	private final CustomerService customerService;
	private final AccountService accountService;
	private final TransactionService transactionService;

	private final CustomerMenu customerMenu;
	private final AccountMenu accountMenu;
	private final TransactionMenu transactionMenu;
	private final Scanner scanner;

	

	public AdminDashboard(CustomerService customerService, AccountService accountService,
			TransactionService transactionService, CustomerMenu customerMenu, AccountMenu accountMenu,
			TransactionMenu transactionMenu, Scanner scanner) {
		super();
		this.customerService = customerService;
		this.accountService = accountService;
		this.transactionService = transactionService;
		this.customerMenu = customerMenu;
		this.accountMenu = accountMenu;
		this.transactionMenu = transactionMenu;
		this.scanner = scanner;
	}



	public void start() {

		while (true) {
			displayBankSummary();

			
			System.out.println("===============ADMIN  DASHBOARD=============");
			System.out.println("1. Customer Management");
			System.out.println("2. Account Management");
			System.out.println("3. Transfer Management");
			System.out.println("4. Search Transaction");
			System.out.println("5. Dashboard Statistics");
			System.out.println("6. Logout");
			System.out.println("=================================================");
			System.out.println("Choose Option:");
			
			int choice = InputUtil.readMenuChoice(scanner, 1, 6);

			switch (choice) {
			case 1:
				customerMenu.start();
				return;
			case 2:
				accountMenu.start();
				break;
			case 3:
				transactionMenu.start();
				break;
			case 4:
				break;
			case 5:
				break;
			case 6:
				Session.logout();
			    System.out.println("Logged out successfully.");
			    return;
			default:
				System.out.println("Invalid option!");

			}// end of switch
		} // end of while

	}//end of start
	
	private void displayBankSummary() {

	    System.out.println();
	    System.out.println("-------------- BANK SUMMARY ----------------");

	    System.out.printf("Total Customers      : %d%n",
	            customerService.getCustomerCount());

	    System.out.printf("Total Accounts       : %d%n",
	            accountService.getAccountCount());

	    System.out.printf("Active Accounts      : %d%n",
	            accountService.getActiveAccountCount());

	    System.out.printf("Blocked Accounts     : %d%n",
	            accountService.getBlockedAccountCount());

	    System.out.printf("Closed Accounts      : %d%n",
	            accountService.getClosedAccountCount());

	    System.out.printf("%nTotal Bank Balance   : ₹%,.2f%n",
	            accountService.getTotalBalance());

	    System.out.printf("%nTotal Transactions   : %d%n",
	            transactionService.getTransactionCount());

	    System.out.printf("Total Deposits       : ₹%,.2f%n",
	            transactionService.getTotalDeposits());

	    System.out.printf("Total Withdrawals    : ₹%,.2f%n",
	            transactionService.getTotalWithdrawals());

	    System.out.println("--------------------------------------------");
	    System.out.println();
	}
}//end of class
