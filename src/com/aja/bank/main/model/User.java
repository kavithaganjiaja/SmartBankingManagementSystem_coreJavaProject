package com.aja.bank.main.model;

import com.aja.bank.main.enums.UserRole;

public class User {
	private String username;
	private String password;
	private UserRole userRole;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public UserRole getRole() {
		return userRole;
	}

	public void setRole(UserRole userRole) {
		this.userRole = userRole;
	}

	public User(String username, String password, UserRole userRole) {
		super();
		this.username = username;
		this.password = password;
		this.userRole=userRole;

	}
	public User(String username, String password) {
		super();
		this.username = username;
		this.password = password;

	}

	public User() {

	}

	@Override
	public String toString() {
	    return "User [username=" + username + ", role=" + userRole + "]";
	}

}
