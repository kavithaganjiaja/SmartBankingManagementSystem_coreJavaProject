package com.aja.bank.main.auth;

import com.aja.bank.main.enums.UserRole;

public class AuthorizationUtil {
	
	private AuthorizationUtil() {
	}

	public static void requireAdmin() {

		if (!Session.isLoggedIn()) {
			throw new SecurityException("Please login first.");
		}

		if (Session.getLoggedInUser().getRole() != UserRole.ADMIN) {
			throw new SecurityException("Access Denied. Admin privileges required.");
		}
	}

	public static void requireCustomer() {

		if (!Session.isLoggedIn()) {
			throw new SecurityException("Please login first.");
		}

		if (Session.getLoggedInUser().getRole() != UserRole.CUSTOMER) {
			throw new SecurityException("Access Denied. Customer privileges required.");
		}
	}

	

}
