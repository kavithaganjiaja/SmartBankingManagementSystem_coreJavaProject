package com.aja.bank.main.thread;

import com.aja.bank.main.enums.TransactionType;
import com.aja.bank.main.service.TransactionService;

public class TransactionTask implements Runnable {

    private final TransactionService service;

    private final TransactionType transactionType;

    private final long accountNumber;

    private final long targetAccount;

    private final double amount;

    public TransactionTask(
            TransactionService service,
            TransactionType transactionType,
            long accountNumber,
            long targetAccount,
            double amount) {

        this.service = service;
        this.transactionType = transactionType;
        this.accountNumber = accountNumber;
        this.targetAccount = targetAccount;
        this.amount = amount;
    }

    @Override
    public void run() {

        try {

            switch (transactionType) {

                case DEPOSIT:
                    service.deposit(accountNumber, amount);
                    break;

                case WITHDRAW:
                    service.withdraw(accountNumber, amount);
                    break;

                case TRANSFER:
                    service.transfer(
                            accountNumber,
                            targetAccount,
                            amount);
                    break;
            }

            System.out.println(
                    Thread.currentThread().getName()
                    + " completed "
                    + transactionType);

        } catch (Exception e) {

            System.out.println(
                    Thread.currentThread().getName()
                    + " : "
                    + e.getMessage());
        }
    }
}