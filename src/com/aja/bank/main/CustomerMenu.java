package com.aja.bank.main;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.aja.bank.main.auth.AuthorizationUtil;
import com.aja.bank.main.model.Customer;
import com.aja.bank.main.service.CustomerService;
import com.aja.bank.main.util.IdGeneration;
import com.aja.bank.main.util.InputUtil;

public class CustomerMenu {

	private final Scanner scanner;
	private final CustomerService customerService;

	public CustomerMenu(CustomerService customerService, Scanner scanner) {
		this.customerService = customerService;
		this.scanner = scanner;
	}

	public void start() {
		while (true) {

			displayMenu();

			int choice = InputUtil.readMenuChoice(scanner, 1, 6);
			switch (choice) {
			case 1:
				addCustomer();
				break;

			case 2:
				viewCustomer();
				break;

			case 3:
				viewAllCustomers();
				break;

			case 4:
				updateCustomer();
				break;

			case 5:
				deleteCustomer();
				break;

			case 6:
				System.out.println("Returning to Main Menu...");
				return;

			default:
				System.out.println("Invalid service!, Please Select a Service from 1 to 6:");

			}// end of switch

		} // end of while
	}// end of start

	private void displayMenu() {
		System.out.println("************Customer Services**************");
		System.out.println("             1. Add Customers               ");
		System.out.println("             2. View Customer               ");
		System.out.println("             3. View All Customers            ");
		System.out.println("             4. Update Customers               ");
		System.out.println("             5. Delete Customers               ");
		System.out.println("             6. Back         ");
		System.out.println("-----------------------------------------------");

		System.out.println("Select a Service from 1 to 6:");
	}

	private void addCustomer() {

		try {
			AuthorizationUtil.requireAdmin();

			String customerName = InputUtil.readName(scanner);
			LocalDate dob = InputUtil.readDateOfBirth(scanner);
			String pan = InputUtil.readPanNumber(scanner);
			String address = InputUtil.readAddress(scanner);
			String phoneNumber = InputUtil.readPhoneNumber(scanner);
			String userName = InputUtil.readUsername(scanner);
			String password = InputUtil.readPassword(scanner,"Enter Password:  ");
			long customerId = IdGeneration.generateCustomerId();
			

			Customer customer = new Customer(customerName, customerId, phoneNumber, address, dob, pan, userName,
					password);
			System.out.println("Customer ID: "+customerId);
			customerService.addCustomer(customer);
			System.out.println("Customer added successfully.");
		} catch (RuntimeException e) {
			System.out.println(e.getMessage());

		}
		

	}

	private void updateCustomer() {
		try {

			AuthorizationUtil.requireAdmin();

			int customerId = InputUtil.readCustomerId(scanner);

			Customer customer = customerService.getCustomer(customerId);

			if (customer == null) {
				System.out.println("Customer not found.");
				return;
			}
			System.out.println("\nCurrent Customer Details");
			System.out.println("------------------------");
			System.out.println("Customer ID : " + customer.getCustomerId());
			System.out.println("Name        : " + customer.getCustomerName());
			System.out.println("DOB         : " + customer.getDateOfBirth());
			System.out.println("PAN         : " + customer.getPanNumber());
			System.out.println("Phone       : " + customer.getPhoneNumber());
			System.out.println("Address     : " + customer.getAddress());
			System.out.println("------------------------");

			String phone = InputUtil.readPhoneNumber(scanner);

			String address = InputUtil.readAddress(scanner);

			customer.setPhoneNumber(phone);
			customer.setAddress(address);

			customerService.updateCustomer(customer);
			System.out.println("Customer Updated successfully.");
		} catch (RuntimeException e) {
			System.out.println(e.getMessage());
		}
	}

	private void deleteCustomer() {

		try {
			AuthorizationUtil.requireAdmin();

			int id = InputUtil.readCustomerId(scanner);

			customerService.deleteCustomer(id);
			System.out.println("Customer deleted successfully.");
		} catch (RuntimeException e) {
			System.out.println(e.getMessage());
		}

	}

	private void viewCustomer() {

		try {

			int id = InputUtil.readCustomerId(scanner);

			Customer customer = customerService.getCustomer(id);
			System.out.println(customer);
		} catch (RuntimeException e) {
			System.out.println(e.getMessage());
		}

	}

	private void viewAllCustomers() {
		try {
			AuthorizationUtil.requireAdmin();

			List<Customer> customers = customerService.getAllCustomers();

			if (customers.isEmpty()) {
				System.out.println("No customers found.");
			} else {
				customers.forEach(System.out::println);
			}

		} catch (RuntimeException e) {
			System.out.println(e.getMessage());
		}
	}
}
