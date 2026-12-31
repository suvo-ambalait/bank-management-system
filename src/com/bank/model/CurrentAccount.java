package com.bank.model;


public class CurrentAccount extends Account {
    private final double overDraftLimit;

    public CurrentAccount(String accountNumber, String accountHolderName, double balance, double overDraftLimit) {
        super(accountNumber, accountHolderName, balance);
        this.overDraftLimit = overDraftLimit;
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("Current Account Details:");
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Account Holder Name: " + getAccountHolderName());
        System.out.println("Balance: " + getBalance());
        System.out.println("Overdraft Limit: " + overDraftLimit);
    }
}