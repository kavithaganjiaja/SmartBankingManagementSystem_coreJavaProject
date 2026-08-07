package com.aja.bank.main.auth;

import java.time.LocalDate;
import java.util.Scanner;

import com.aja.bank.main.AdminDashboard;
import com.aja.bank.main.CustomerDashboard;
import com.aja.bank.main.service.AuditService;
import com.aja.bank.main.thread.AuditExecutor;
import com.aja.bank.main.thread.AuditTask;
import com.aja.bank.main.util.InputUtil;

public class AuthMenu {

	private final LoginService loginService;
	private final AdminDashboard adminDashboard;
	private final CustomerDashboard customerDashboard;
	private final Scanner scanner;
	private final AuditService auditService;

	public AuthMenu(LoginService loginService, AdminDashboard adminDashboard,CustomerDashboard customerDashboard,
					Scanner scanner,AuditService auditService) {

		this.loginService = loginService;
		this.adminDashboard = adminDashboard;
		this.customerDashboard=customerDashboard;
		this.auditService=auditService;
		this.scanner = scanner;
	}

	public void start() {

		while (true) {

			displayMenu();

			int choice = InputUtil.readMenuChoice(scanner, 1, 4);
			

			switch (choice) {

			case 1:
				adminLogin();
				break;

			case 2:
				customerLogin();
				break;
			case 3:
				forgotPassword();
				break;
			case 4:
				System.out.println("Thank you for using Smart Banking System.");
				return;

			default:
				System.out.println("Invalid choice!");

			}
		}
	}

	private void displayMenu() {

		System.out.println();
		System.out.println("=========== SMART BANKING SYSTEM ===========");
		System.out.println("1. Admin Login");
		System.out.println("2. Customer Login");
		System.out.println("3. Forgot Password");
		System.out.println("4. Exit");
		System.out.println("============================================");
		System.out.print("Enter Choice : ");

	}

	private void adminLogin() {

		
		String username = InputUtil.readUsername(scanner);

		System.out.print("Password : ");
		String password = scanner.nextLine();

		if (loginService.adminLogin(username, password)) {

			System.out.println("Admin Login Successful.");
			
			AuditExecutor.execute(
			
			new AuditTask(auditService,
					username,
			        "ADMIN",
			        "LOGIN",
			        "Administrator logged in successfully")
			);
			adminDashboard.start();

		} else {

			System.out.println("Invalid Username or Password.");

		}

	}

	private void customerLogin() {
		
	    String username = InputUtil.readUsername(scanner);

	    
	    String password = InputUtil.readPassword(scanner,"Enter Password:  ");

	    if (loginService.customerLogin(username, password)) {

	        System.out.println("Customer Login Successful.");

	        customerDashboard.start();

	    } else {

	        System.out.println("Invalid username or password.");
	    }

		}
	
	private void forgotPassword() {

	    System.out.print("Customer ID : ");
	    int customerId = InputUtil.readCustomerId(scanner);

	    System.out.print("PAN Number : ");
	    String pan = InputUtil.readPanNumber(scanner);

	    System.out.print("Date of Birth (yyyy-MM-dd): ");
	    LocalDate dob = InputUtil.readDateOfBirth(scanner);

	    
	    String password = InputUtil.readPassword(scanner,"Enter Password: ");

	    loginService.forgotPassword(
	            customerId,
	            pan,
	            dob,
	            password);

	    System.out.println("Password changed successfully.");
	}

}