package com.aja.bank.main.auth;

import com.aja.bank.main.model.Customer;
import com.aja.bank.main.model.User;

public class Session {
	private static User loggedInUser;
	private static Customer loggedInCustomer;
	


	private Session() {
	}

	public static void login(User user,Customer customer) {
		loggedInUser = user;
		loggedInCustomer=customer;
	}
	

	public static void logout() {
		loggedInUser = null;
		loggedInCustomer=null;
	}
	public static Customer getLoggedInCustomer() {
	    return loggedInCustomer;
	}

	public static User getLoggedInUser() {
		return loggedInUser;
	}

	public static boolean isLoggedIn() {
		return loggedInUser != null;
	}

}
