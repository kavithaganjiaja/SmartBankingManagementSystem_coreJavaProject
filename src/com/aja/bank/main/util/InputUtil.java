package com.aja.bank.main.util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.regex.Pattern;

import com.aja.bank.main.enums.AccountStatus;
import com.aja.bank.main.enums.AccountType;
import com.aja.bank.main.enums.Branch;

public class InputUtil {
	//private static final Pattern USERNAME_PATTERN =
	       // Pattern.compile("^[A-Za-z][A-Za-z0-9._]{4,19}$");
	
	private static final Pattern PASSWORD_PATTERN =
	        Pattern.compile(
	                "^(?=.*[a-z])"
	              + "(?=.*[A-Z])"
	              + "(?=.*\\d)"
	              + "(?=.*[@#$%^&+=!])"
	              + "(?=\\S+$)"
	              + ".{8,20}$");


	public static int readCustomerId(Scanner scanner) {
		
		
		while (true) {
			try {
				System.out.print("Enter Customer ID:");
				String input = scanner.nextLine();
				int customerId = Integer.parseInt(input);
				if (customerId > 0) {
					return customerId;
				}
				System.out.println("Customer ID must be greater than zero.");

			} catch (Exception e) {
				System.out.println("Please enter numbers only.");

			}
		}
	}

	public static String readPhoneNumber(Scanner scanner) {

		while (true) {

			System.out.print("Enter Phone Number: ");

			String phone = scanner.nextLine().trim();

			if (phone.matches("\\d{10}")) {
				return phone;
			}

			System.out.println("Phone number must contain exactly 10 digits.");
		}

	}

	public static String readName(Scanner scanner) {

		while (true) {

			System.out.print("Enter Customer Name:");
			String customerName = scanner.nextLine().trim();

			if (customerName.isEmpty()) {
				System.out.println("Name cannot be empty.");
				continue;
			}

			if (!customerName.matches("[A-Za-z ]+")) {

				System.out.println("Name should contain only letters.");
				continue;

			}
			return customerName;

		}
	}

	public static String readAddress(Scanner scanner) {

		while (true) {
			System.out.print("Enter Customer Address: ");
			String address = scanner.nextLine().trim();

			if (address.isEmpty()) {
	            System.out.println("Address cannot be empty.");
	            continue;
	        }

	        if (!address.matches(".*[A-Za-z].*")) {
	            System.out.println("Address must contain at least one alphabet.");
	            continue;
	        }

	        if (!address.matches("[A-Za-z0-9,./\\-\\s]+")) {
	            System.out.println("Address contains invalid characters.");
	            continue;
	        }

	        return address;
		}

	}

	public static long readAccountNumber(Scanner scanner, String message) {

		while (true) {

			try {

				System.out.print(message);

				long accountNumber = Long.parseLong(scanner.nextLine().trim());

				if (accountNumber > 0) {
					return accountNumber;
				}

				System.out.println("Account number must be positive.");

			} catch (NumberFormatException e) {

				System.out.println("Please enter numbers only.");

			}

		}
	}

	public static double readOpeningBalance(Scanner scanner) {

		while (true) {

			try {
				System.out.print("Enter Opening Bal:");
				double balance = Double.parseDouble(scanner.nextLine().trim());
				if (balance >= 0) {
					return balance;
				}
				System.out.println("Balance cannot be negative.");

			} catch (NumberFormatException e) {
				System.out.println("Please enter numbers only.");

			}
		}

	}

	public static AccountType readAccountType(Scanner scanner) {
		while (true) {
			System.out.println("Enter Account Type(SAVINGS,CURRENT,SALARY) :");

			try {
				return AccountType.valueOf(scanner.nextLine().trim().toUpperCase());

			} catch (IllegalArgumentException e) {
				System.out.println("Invalid account type.");

			}

		}
	}

	public static AccountStatus readAccountStatus(Scanner scanner) {
		while (true) {
			System.out.print("Enter Account Status(ACTIVE,BLOCKED,CLOSED):");

			try {
				return AccountStatus.valueOf(scanner.nextLine().trim().toUpperCase());
			} catch (IllegalArgumentException e) {
				System.out.println("Invalid account status.");
			}

		}

	}

	public static double readAmount(Scanner scanner) {

		while (true) {

			try {

				System.out.print("Enter Amount: ");

				double amount = Double.parseDouble(scanner.nextLine().trim());

				if (amount > 0) {

					return amount;
				}

				System.out.println("Amount must be greater than zero.");

			} catch (NumberFormatException e) {

				System.out.println("Please enter numbers only.");

			}

		}

	}

	
	public static long readTransactionId(Scanner scanner) {

		while (true) {

			try {

				System.out.print("Enter Transaction ID: ");

				long id = Long.parseLong(scanner.nextLine().trim());

				if (id > 0) {
					return id;
				}

				System.out.println("Transaction ID must be positive.");

			} catch (Exception e) {

				System.out.println("Please enter numbers only.");

			}
		}
	}

	public static LocalDate readDateOfBirth(Scanner scanner) {

		while (true) {

			try {

				System.out.print("Enter Date of Birth (yyyy-MM-dd): ");

				return LocalDate.parse(scanner.nextLine().trim());

			} catch (DateTimeParseException e) {

				System.out.println("Invalid date format. Use yyyy-MM-dd");

			}
		}
	}

	public static String readPanNumber(Scanner scanner) {

		while (true) {

			System.out.print("Enter PAN Number: ");

			String pan = scanner.nextLine().trim().toUpperCase();

			if (pan.matches("[A-Z]{5}[0-9]{4}[A-Z]")) {
				return pan;
			}

			System.out.println("Invalid PAN Number.");
		}
	}

	public static int readMenuChoice(Scanner scanner, int min, int max) {

		while (true) {
			try {

				String input = scanner.nextLine().trim();

				int choice = Integer.parseInt(input);

				if (choice >= min && choice <= max) {
					return choice;
				}

				System.out.println("Please enter a choice between " + min + " and " + max + ".");

			} catch (NumberFormatException e) {

				System.out.println("Please enter numbers only.");

			}
		}
	}

	public static Branch readBranch(Scanner scanner) {

		while (true) {

			System.out.println("Select Branch");

			Branch[] branches = Branch.values();

			for (int i = 0; i < branches.length; i++) {

				System.out.println((i + 1) + ". " + branches[i]);
			}

			try {

				int choice = Integer.parseInt(scanner.nextLine().trim());

				if (choice >= 1 && choice <= branches.length) {

					return branches[choice - 1];
				}

				System.out.println("Please select a valid branch.");

			} catch (NumberFormatException e) {

				System.out.println("Please enter numbers only.");
			}
		}
	}
	
	public static String readUsername(Scanner scanner) {

	    while (true) {

	        System.out.print("Enter Username: ");

	        String username = scanner.nextLine().trim();

	        if (username.isEmpty()) {
	            System.out.println("Username cannot be empty.");
	            continue;
	        }

	        if (!username.matches("[A-Za-z ]+")) {

				System.out.println("Username should contain only letters.");
				continue;

			
	        }

	        return username;
	    }
	}
	
	public static String readPassword(Scanner scanner, String message) {

	    while (true) {

	        System.out.print(message);

	        String password = scanner.nextLine();

	        if (!PASSWORD_PATTERN.matcher(password).matches()) {

	            System.out.println(
	                    "Invalid password.\n"
	                    + "Password must:\n"
	                    + "- Be 8 to 20 characters long\n"
	                    + "- Contain at least one uppercase letter\n"
	                    + "- Contain at least one lowercase letter\n"
	                    + "- Contain at least one digit\n"
	                    + "- Contain at least one special character (@#$%^&+=!)\n"
	                    + "- Not contain spaces");

	            continue;
	        }

	        return password;
	    }
	}

}
