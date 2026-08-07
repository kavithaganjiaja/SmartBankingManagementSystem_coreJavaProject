package com.aja.bank.main.util;

import java.time.LocalDate;
import java.util.regex.Pattern;

import com.aja.bank.main.model.Customer;

public class CustomerValidator {

	private static final Pattern PHONE_PATTERN = Pattern.compile("^\\d{10}$");

	public static void validateCustomer(Customer customer) {

		if (customer.getCustomerId() <= 0) {
			throw new IllegalArgumentException("Customer ID must be greater than zero.");
		}

		
		if (!PHONE_PATTERN.matcher(customer.getPhoneNumber()).matches()) {
			throw new IllegalArgumentException("Phone number must contain exactly 10 digits.");
		}
		if (customer.getAddress().isEmpty()) {
		    throw new IllegalArgumentException("Address cannot be empty.");
		}

		if (!customer.getAddress().matches(".*[A-Za-z].*")) {
		    throw new IllegalArgumentException("Address must contain at least one alphabet.");
		}

		if (!customer.getAddress().matches("[A-Za-z0-9,./\\-\\s]+")) {
		    throw new IllegalArgumentException("Address contains invalid characters.");
		}
		if (!customer.getPanNumber().matches("[A-Z]{5}[0-9]{4}[A-Z]")) {
		    throw new IllegalArgumentException("Invalid PAN Number.");
		}
		if (customer.getDateOfBirth().isAfter(LocalDate.now().minusYears(18))) {
		    throw new IllegalArgumentException("Customer must be at least 18 years old.");
		}

	}

}
