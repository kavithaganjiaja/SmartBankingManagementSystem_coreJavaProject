package com.aja.bank.main.model;


import java.time.LocalDateTime;

import com.aja.bank.main.enums.TransactionStatus;
import com.aja.bank.main.enums.TransactionType;

public class Transaction {
	private long transactionId;
	private long accountNumber;
	private LocalDateTime transactionDate;
	private double  amount;
	private double  balanceAfterTransaction;
	private TransactionType transactionType;
	private TransactionStatus transactionStatus;
	private long customerId;
	private String referenceNumber;
	private Long targetAccountNumber;
	private String description;
	private String initiatedBy;
	
	

	public long getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(long transactionId) {
		this.transactionId = transactionId;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public LocalDateTime getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(LocalDateTime transactionDate) {
		this.transactionDate = transactionDate;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public double getBalanceAfterTransaction() {
		return balanceAfterTransaction;
	}

	public void setBalanceAfterTransaction(double balanceAfterTransaction) {
		this.balanceAfterTransaction = balanceAfterTransaction;
	}

	public TransactionStatus getTransactionStatus() {
		return transactionStatus;
	}

	public void setTransactionStatus(TransactionStatus transactionStatus) {
		this.transactionStatus = transactionStatus;
	}

	public TransactionType getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(TransactionType transactionType) {
		this.transactionType = transactionType;
	}

	public long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(long customerId) {
		this.customerId = customerId;
	}

	public String getReferenceNumber() {
		return referenceNumber;
	}

	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
	}

	public Long getTargetAccountNumber() {
		return targetAccountNumber;
	}

	public void setTargetAccountNumber(Long targetAccountNumber) {
		this.targetAccountNumber = targetAccountNumber;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(String initiatedBy) {
		this.initiatedBy = initiatedBy;
	}
	
	public Transaction(long transactionId, long accountNumber, LocalDateTime transactionDate, double amount,
			double balanceAfterTransaction, TransactionType transactionType, TransactionStatus transactionStatus,
			long customerId, String referenceNumber, Long targetAccountNumber, String description,
			String initiatedBy) {
		super();
		this.transactionId = transactionId;
		this.accountNumber = accountNumber;
		this.transactionDate = transactionDate;
		this.amount = amount;
		this.balanceAfterTransaction = balanceAfterTransaction;
		this.transactionType = transactionType;
		this.transactionStatus = transactionStatus;
		this.customerId = customerId;
		this.referenceNumber = referenceNumber;
		this.targetAccountNumber = targetAccountNumber;
		this.description = description;
		this.initiatedBy = initiatedBy;
	}

	public Transaction() {

	}

	public Transaction(long transactionId,long accountNumber,LocalDateTime transactionDate,double amount, 
			double balanceAfterTransaction,TransactionType transactionType,TransactionStatus transactionStatus) {

	    this.transactionId = transactionId;
	    this.accountNumber = accountNumber;
	    this.transactionDate = transactionDate;
	    this.amount = amount;
	    this.balanceAfterTransaction = balanceAfterTransaction;
	    this.transactionType = transactionType;
	    this.transactionStatus = transactionStatus;
	}

	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", accountNumber=" + accountNumber + ", transactionDate="
				+ transactionDate + ", amount=" + amount + ", balanceAfterTransaction=" + balanceAfterTransaction
				+ ", transactionType=" + transactionType + ", transactionStatus=" + transactionStatus + ", customerId="
				+ customerId + ", referenceNumber=" + referenceNumber + ", targetAccountNumber=" + targetAccountNumber
				+ ", description=" + description + ", initiatedBy=" + initiatedBy + "]";
	}

	
}
