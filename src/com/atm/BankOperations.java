package com.atm;

/**
 * Handles the core business logic of the ATM like withdrawals, deposits, and transfers.
 */
public class BankOperations {
    private UserAccount currentAccount;

    public BankOperations(UserAccount account) {
        this.currentAccount = account;
    }

    public String withdraw(double amount) {
        if (amount <= 0) {
            return "Invalid amount. Please enter a positive value.";
        }
        if (currentAccount.getBalance() >= amount) {
            double newBalance = currentAccount.getBalance() - amount;
            currentAccount.setBalance(newBalance);
            currentAccount.addTransaction(new Transaction("Withdrawal", amount));
            return "Successfully withdrawn: $" + amount + "\nCurrent Balance: $" + currentAccount.getBalance();
        } else {
            return "Insufficient balance.";
        }
    }

    public String deposit(double amount) {
        if (amount <= 0) {
            return "Invalid amount. Please enter a positive value.";
        }
        double newBalance = currentAccount.getBalance() + amount;
        currentAccount.setBalance(newBalance);
        currentAccount.addTransaction(new Transaction("Deposit", amount));
        return "Successfully deposited: $" + amount + "\nCurrent Balance: $" + currentAccount.getBalance();
    }

    public String transfer(String targetAccount, double amount) {
        if (amount <= 0) {
            return "Invalid amount. Please enter a positive value.";
        }
        if (currentAccount.getBalance() >= amount) {
            double newBalance = currentAccount.getBalance() - amount;
            currentAccount.setBalance(newBalance);
            currentAccount.addTransaction(new Transaction("Transfer to Account " + targetAccount, amount));
            return "Successfully transferred $" + amount + " to account " + targetAccount + "\nCurrent Balance: $" + currentAccount.getBalance();
        } else {
            return "Insufficient balance for transfer.";
        }
    }

    public double checkBalance() {
        return currentAccount.getBalance();
    }

    public String getTransactionHistory() {
        if (currentAccount.getTransactionHistory().isEmpty()) {
            return "No transactions found.";
        }
        StringBuilder history = new StringBuilder();
        history.append("--- Transaction History ---\n");
        for (Transaction t : currentAccount.getTransactionHistory()) {
            history.append(t.getTransactionDetails()).append("\n");
        }
        return history.toString();
    }
}
