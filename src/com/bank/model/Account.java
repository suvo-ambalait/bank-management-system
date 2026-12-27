package com.bank.model;

import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;

public abstract class Account {
    private final String accountNumber;
    private String accountHolderName;
    private double balance;

    Account(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    };

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid deposit amount. Please enter a positive value.");
        }
        balance += amount;
    }

    public void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid withdrawal amount. Please enter a positive value.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance for the withdrawal.");
        }
        balance -= amount;
    }

    public abstract void displayAccountDetails();
}