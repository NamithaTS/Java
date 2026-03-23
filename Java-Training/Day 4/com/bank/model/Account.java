package com.bank.model;

import com.bank.exception.InvalidAmountException;
import com.bank.exception.InsufficientBalanceException;

public class Account {

    private String holderName;
    private double currentBalance;

    // Constructor
    public Account(String holderName, double currentBalance) {
        this.holderName = holderName;
        this.currentBalance = currentBalance;
    }

    // Deposit method
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount should be greater than zero");
        }

        currentBalance += amount;
        System.out.println("Amount credited: " + amount);
    }

    // Withdraw method
    public void withdraw(double amount)
            throws InvalidAmountException, InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException("Enter a valid withdrawal amount");
        }

        if (amount > currentBalance) {
            throw new InsufficientBalanceException("Balance is not sufficient");
        }

        currentBalance -= amount;
        System.out.println("Amount debited: " + amount);
    }

    // Display balance
    public void displayBalance() {
        System.out.println("Available Balance: " + currentBalance);
    }

    // Extra method (adds uniqueness)
    public String getAccountHolder() {
        return holderName;
    }
}