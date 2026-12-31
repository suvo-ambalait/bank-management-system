package com.bank.model;

import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;

/**
 * Base class for all bank accounts
 * 
 * Holds the data every account shares (account number, account holder name, and
 * balance) and provides methods to deposit and withdraw money.
 */

public abstract class Account {
    /** Unique account number. Never change after account is created */
    private final String accountNumber;

    /** Full name of the account holder */
    private String accountHolderName;

    /** Current balance. Changed only by deposit() and withdraw() */
    private double balance;

    /**
     * Creates an account with the given details
     * 
     * @param accountNumber     Unique account number
     * @param accountHolderName full name of the account holder
     * @param initialBalance    Initial balance of the account. Must be
     *                          non-negative.
     */
    protected Account(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    /**
     * Returns the unique account number of this account
     * 
     * @return account number of this account
     */
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Returns the full name of the account holder
     * 
     * @return full name of the account holder
     */
    public String getAccountHolderName() {
        return accountHolderName;
    }

    /**
     * Returns the current balance of the account
     * 
     * @return current balance of the account
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Deposits the specified amount into the account
     * 
     * @param amount The amount to deposit. Must be positive.
     * @throws InvalidAmountException if the amount is not positive
     */
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid deposit amount. Please enter a positive value.");
        }
        balance += amount;
    }

    /**
     * Withdraws the specified amount from the account
     * 
     * @param amount The amount to withdraw. Must be positive and not exceed the
     *               current balance.
     * @throws InvalidAmountException       if the amount is not positive
     * @throws InsufficientBalanceException if the amount exceeds the current
     *                                      balance
     */
    public void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid withdrawal amount. Please enter a positive value.");
        }
        if (amount > getWithdrawableAmount()) {
            throw new InsufficientBalanceException("Insufficient balance for the withdrawal.");
        }
        balance -= amount;
    }

    /**
     * Updates the account holder's name
     * 
     * @param newName The new name of the account holder. Must not be null or empty.
     * @throws IllegalArgumentException if the new name is null or empty
     */
    public void updateAccountHolderName(String newName) {
        this.accountHolderName = validateName(newName);
    }

    /**
     * Returns the amount that can be withdrawn from the account. This method can
     * be overridden by subclasses to implement specific withdrawal rules.
     * 
     * @return The withdrawable amount
     */

   
    protected double getWithdrawableAmount() {
        return balance;
    }

    /**
     * Validates the account holder's name
     * 
     * @param name The name to validate
     * @return The trimmed name if valid
     * @throws IllegalArgumentException if the name is null or empty
     */

    private String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be null or empty.");
        }
        return name.trim();
    }

    /**
     * Displays the details of the account
     */
    public abstract void displayAccountDetails();
}