package com.bank.model;

import com.bank.exception.InvalidAmountException;

/**
 * Savings account is a kind of account where customer get profit on the
 * balance.
 * Need minimum balance to maintain the account.
 */

public class SavingsAccount extends Account {
    public static final double MINIMUM_BALANCE = 500;
    private final double interestRate;

    public SavingsAccount(String accountNumber, String accountHolderName, double initialBalance,
            double interestRate) {
        super(accountNumber, accountHolderName, initialBalance);
        if (initialBalance < MINIMUM_BALANCE) {
            throw new IllegalArgumentException(
                    "Initial balance must be at least " + MINIMUM_BALANCE + " to open an account.");
        }
        if (interestRate < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative.");
        }

        this.interestRate = interestRate;

    }

    public double getInterestRate() {
        return interestRate;
    }

    public double calculateInterest() {
        return getBalance() * interestRate / 100;
    }

    public void applyInterest() throws InvalidAmountException {
        double interest = calculateInterest();
        if (interest > 0) {
            deposit(interest);
        }
    }

    @Override
    protected double getWithdrawableAmount() {
        return getBalance() - MINIMUM_BALANCE;
    }


    @Override
    public void displayAccountDetails() {
        System.out.println("Savings Account Details:");
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Account Holder Name: " + getAccountHolderName());
        System.out.println("Balance: " + getBalance());
        System.out.println("Interest Rate: " + interestRate);
    }

}