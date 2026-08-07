package com.aja.bank.main.auth;

import java.time.LocalDate;

public interface LoginService {

	boolean adminLogin(String username, String password);

	boolean customerLogin(String username, String password);

	boolean changePassword(int customerId, String oldPassword, String newPassword);

	boolean forgotPassword(int customerId, String panNumber, LocalDate dob, String newPassword);

}
