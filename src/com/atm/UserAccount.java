package com.atm;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user's bank account, holding their ID, PIN, balance, and transaction history.
 */
public class UserAccount {
    private String userId;
    private String pin;
    private double balance;
    private List<Transaction> transactionHistory;

    public UserAccount(String userId, String pin, double initialBalance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public boolean validatePin(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void addTransaction(Transaction transaction) {
        transactionHistory.add(transaction);
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }
}
