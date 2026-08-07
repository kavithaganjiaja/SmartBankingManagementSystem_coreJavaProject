package com.aja.bank.main;

import java.util.List;
import java.util.Scanner;

import com.aja.bank.main.auth.AuthorizationUtil;
import com.aja.bank.main.enums.AccountStatus;
import com.aja.bank.main.enums.AccountType;
import com.aja.bank.main.enums.Branch;
import com.aja.bank.main.exception.AccountNotFoundException;
import com.aja.bank.main.exception.CustomerNotFoundException;
import com.aja.bank.main.exception.DuplicateAccountException;
import com.aja.bank.main.model.Account;
import com.aja.bank.main.service.AccountService;
import com.aja.bank.main.util.IdGeneration;
import com.aja.bank.main.util.InputUtil;

public class AccountMenu {
	private final Scanner scanner;
	private final AccountService accountService;

	public AccountMenu(AccountService accountService, Scanner scanner) {
		super();
		this.accountService = accountService;
		this.scanner = scanner;
	}

	public void start() {
		while (true) {

			displayMenu();
			int choice = InputUtil.readMenuChoice(scanner, 1, 8);
			switch (choice) {
			case 1:
				addAccount();
				break;

			case 2:
				viewAccount();
				break;

			case 3:
				List<Account> viewAllAccounts = accountService.getAllAccounts();

				if (viewAllAccounts.isEmpty()) {

					System.out.println("No Accounts found.");

				} else {

					for (Account account : viewAllAccounts) {

					    System.out.println("----------------------------------------");
					    System.out.println("Account Number : " + account.getAccountNumber());
					    System.out.println("Customer ID    : " + account.getCustomerId());
					    System.out.println("Branch         : " + account.getBranch());
					    System.out.println("IFSC Code      : " + account.getIfscCode());
					    System.out.println("Account Type   : " + account.getAccountType());
					    System.out.println("Status         : " + account.getAccountStatus());
					    System.out.printf("Balance        : ₹%.2f%n", account.getBalance());
					    System.out.println("Created On     : " + account.getCreatedDate());
					}
					System.out.println("----------------------------------------");

				}

				break;

			case 4:
				deleteAccount();
				break;
			case 5:
				blockAccount();
				break;
			case 6:
				UnblockAccount();
				break;
			case 7:
				closeAccount();
				break;

			case 8:
				System.out.println("Returning to Main Menu...");
				return;

			default:
				System.out.println("Invalid service!, Please choose between 1 to 9");

			}// end of switch

		} // end of while
	}// end of start

	private void displayMenu() {
		System.out.println("************Account Services**************");
		System.out.println("             1. Open Account               ");
		System.out.println("             2. View Account               ");
		System.out.println("             3. View All Accounts            ");
		System.out.println("             4. Delete Account               ");
		System.out.println("             5. Block Account               ");
		System.out.println("             6. Unblock Account               ");
		System.out.println("             7. Close Account         ");
		System.out.println("             8. Back         ");
		System.out.println("-----------------------------------------------");

		System.out.println("Enter your choice (1-8): ");
	}

	private void addAccount() {
		AuthorizationUtil.requireAdmin();
		
		long customerId = InputUtil.readCustomerId(scanner);
		AccountType accountType = InputUtil.readAccountType(scanner);
		AccountStatus accountStatus = InputUtil.readAccountStatus(scanner);
		long accountNumber=IdGeneration.generateAccountNumber();
		double balance = InputUtil.readOpeningBalance(scanner);	
		Branch branch = InputUtil.readBranch(scanner);
		String ifscCode = branch.getIfscCode();
		

		
		while (true) {
			
			try {
				Account account = new Account(accountNumber, customerId, balance, accountType, accountStatus,branch,ifscCode);
				accountService.addAccount(account);
				System.out.println();
				System.out.println("===== ACCOUNT CREATED SUCCESSFULLY =====");
				System.out.println("Account Number : " + accountNumber);
				System.out.println("Customer ID    : " + customerId);
				System.out.println("Branch         : " + branch);
				System.out.println("IFSC Code      : " + ifscCode);
				System.out.println("Account Type   : " + accountType);
				System.out.printf("Opening Balance: ₹%.2f%n", balance);
				System.out.println("Status         : " + accountStatus);
				System.out.println("========================================");

				System.out.println("Account added successfully.");
				break;
			} catch (CustomerNotFoundException e) {

	            System.out.println(e.getMessage());
	            System.out.println("Please enter a valid Customer ID.");

	        } catch (DuplicateAccountException e) {
				System.out.println(e.getMessage());

			}
		}
	}

	private void deleteAccount() {
		AuthorizationUtil.requireAdmin();
		long accountNumber = InputUtil.readAccountNumber(scanner, "Enter Account number");
		try {
			accountService.deleteAccount(accountNumber);
			System.out.println("Account deleted successfully.");
		} catch (AccountNotFoundException e) {
			System.out.println(e.getMessage());
		}

	}

	private void viewAccount() {
		long accountNumber = InputUtil.readAccountNumber(scanner, "Enter Account number");

		try {
			Account account = accountService.getAccount(accountNumber);
			System.out.println();
			System.out.println("========== ACCOUNT DETAILS ==========");
			System.out.println("Account Number : " + account.getAccountNumber());
			System.out.println("Customer ID    : " + account.getCustomerId());
			System.out.println("Branch         : " + account.getBranch());
			System.out.println("IFSC Code      : " + account.getIfscCode());
			System.out.println("Account Type   : " + account.getAccountType());
			System.out.println("Status         : " + account.getAccountStatus());
			System.out.printf("Balance        : ₹%.2f%n", account.getBalance());
			System.out.println("Created On     : " + account.getCreatedDate());
			System.out.println("=====================================");
		} catch (AccountNotFoundException e) {
			System.out.println(e.getMessage());
		}

	}

	private void blockAccount() {
		try {

			AuthorizationUtil.requireAdmin();

			long accountNumber = InputUtil.readAccountNumber(scanner, "Enter Account number:");

			accountService.blockAccount(accountNumber);

			System.out.println("Account blocked successfully.");

		} catch (RuntimeException e) {

			System.out.println(e.getMessage());

		}

	}

	private void UnblockAccount() {

		try {

			AuthorizationUtil.requireAdmin();

			long accountNumber = InputUtil.readAccountNumber(scanner, "Enter Account Number");

			accountService.unblockAccount(accountNumber);

			System.out.println("Account activated successfully.");

		} catch (RuntimeException e) {

			System.out.println(e.getMessage());

		}

	}

	private void closeAccount() {
		try {

			AuthorizationUtil.requireAdmin();

			long accountNumber = InputUtil.readAccountNumber(scanner, "Enter Account Number");

			accountService.closeAccount(accountNumber);

			System.out.println("Account closed successfully.");

		} catch (RuntimeException e) {

			System.out.println(e.getMessage());

		}

	}

}
