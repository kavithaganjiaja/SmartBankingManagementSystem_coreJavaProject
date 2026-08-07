package com.aja.bank.main.thread;

import com.aja.bank.main.service.TransactionService;

public class CustomerTransactionTask implements Runnable {

    private final TransactionService transactionService;
    private final String customerName;
    private final String transactionType;
    private final long fromAccount;
    private final long toAccount;
    private final double amount;

    public CustomerTransactionTask(
            TransactionService transactionService,
            String customerName,
            String transactionType,
            long fromAccount,
            long toAccount,
            double amount) {

        this.transactionService = transactionService;
        this.customerName = customerName;
        this.transactionType = transactionType;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
    }

    @Override
    public void run() {

        System.out.println(
                Thread.currentThread().getName()
                + " -> "
                + customerName
                + " started "
                + transactionType);

        try {

            switch (transactionType.toUpperCase()) {

                case "DEPOSIT":
                    transactionService.deposit(fromAccount, amount);
                    break;

                case "WITHDRAW":
                    transactionService.withdraw(fromAccount, amount);
                    break;

                case "TRANSFER":
                    transactionService.transfer(fromAccount, toAccount, amount);
                    break;

                default:
                    System.out.println("Invalid transaction type.");
            }

            System.out.println(
                    Thread.currentThread().getName()
                    + " -> "
                    + customerName
                    + " completed "
                    + transactionType);

        } catch (Exception e) {

            System.out.println(
                    Thread.currentThread().getName()
                    + " -> "
                    + customerName
                    + " : "
                    + e.getMessage());
        }
    }
}