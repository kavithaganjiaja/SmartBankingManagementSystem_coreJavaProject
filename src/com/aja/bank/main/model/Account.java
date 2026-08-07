package com.aja.bank.main.model;

import java.time.LocalDateTime;

import com.aja.bank.main.enums.AccountStatus;
import com.aja.bank.main.enums.AccountType;
import com.aja.bank.main.enums.Branch;

public class Account {
	private long accountNumber;
	private long customerId;
	private double balance;
	private AccountType accountType;
	private AccountStatus accountStatus;
	private Branch branch;
	private String ifscCode;
	private LocalDateTime createdDate= LocalDateTime.now();
	

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(long customerId) {
		this.customerId = customerId;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public AccountType getAccountType() {
		return accountType;
	}

	public void setAccountType(AccountType accountType) {
		this.accountType = accountType;
	}

	public AccountStatus getAccountStatus() {
		return accountStatus;
	}

	public void setAccountStatus(AccountStatus accountStatus) {
		this.accountStatus = accountStatus;
	}
	
	public Branch getBranch() {
		return branch;
	}

	public void setBranch(Branch branch) {
		this.branch = branch;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	
	public LocalDateTime getCreatedDate() {
	    return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
	    this.createdDate = createdDate;
	}
	
	public Account() {

	}

	public Account(long accountNumber, long customerId, double balance, AccountType accountType,
			AccountStatus accountStatus,Branch branch, String ifscCode) {
		super();
		this.accountNumber = accountNumber;
		this.customerId = customerId;
		this.balance = balance;
		this.accountType = accountType;
		this.accountStatus = accountStatus;
		this.branch=branch;
		this.ifscCode = ifscCode;
		
	}


	@Override
	public String toString() {
	    return "Account [accountNumber=" + accountNumber
	            + ", customerId=" + customerId
	            + ", balance=" + balance
	            + ", accountType=" + accountType
	            + ", accountStatus=" + accountStatus
	            + ", branch=" + branch
	            + ", ifscCode=" + ifscCode
	            + ", createdDate=" + createdDate
	            + "]";
	}

	

		
}
