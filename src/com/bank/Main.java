package com.bank;


import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.SavingsAccount;

public class Main{
    public static void main(String args[]){
       SavingsAccount account = new SavingsAccount("SA1001", "John Doe", 1000, 10);
       account.displayAccountDetails();
       try{
        account.withdraw(5000);
        System.out.println("5000 withdrawn successfully.");
        account.displayAccountDetails();
       }catch(InvalidAmountException e){
        System.out.println("Error: " + e.getMessage());
       }catch(InsufficientBalanceException e){
        System.out.println("Error: " + e.getMessage());
       }
    }
}