package com.atm;

import javax.swing.*;
import java.awt.*;

public class ATMGui extends JFrame {
    private UserAccount user;
    private BankOperations bankOps;
    private int loginAttempts = 0;
    private final int MAX_ATTEMPTS = 3;

    private JPanel cardPanel;
    private CardLayout cardLayout;

    public ATMGui(UserAccount user) {
        this.user = user;
        this.bankOps = new BankOperations(user);

        setTitle("ATM Interface System");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        cardPanel.add(createLoginPanel(), "Login");
        cardPanel.add(createMainMenuPanel(), "MainMenu");

        add(cardPanel);
        cardLayout.show(cardPanel, "Login");
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Welcome to ATM System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel userPanel = new JPanel(new FlowLayout());
        userPanel.add(new JLabel("User ID: "));
        JTextField userIdField = new JTextField(15);
        userPanel.add(userIdField);

        JPanel pinPanel = new JPanel(new FlowLayout());
        pinPanel.add(new JLabel("PIN:      "));
        JPasswordField pinField = new JPasswordField(15);
        pinPanel.add(pinField);

        JButton loginButton = new JButton("Login");
        
        loginButton.addActionListener(e -> {
            String enteredId = userIdField.getText();
            String enteredPin = new String(pinField.getPassword());

            if (user.getUserId().equals(enteredId) && user.validatePin(enteredPin)) {
                JOptionPane.showMessageDialog(this, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                cardLayout.show(cardPanel, "MainMenu");
            } else {
                loginAttempts++;
                int attemptsLeft = MAX_ATTEMPTS - loginAttempts;
                if (loginAttempts >= MAX_ATTEMPTS) {
                    JOptionPane.showMessageDialog(this, "Maximum attempts exceeded. Account locked.", "Locked", JOptionPane.ERROR_MESSAGE);
                    System.exit(0);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials. Attempts left: " + attemptsLeft, "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        panel.add(titleLabel);
        panel.add(userPanel);
        panel.add(pinPanel);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(loginButton);
        panel.add(buttonPanel);

        return panel;
    }

    private JPanel createMainMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel welcomeLabel = new JLabel("ATM Main Menu", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(welcomeLabel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        
        JButton btnWithdraw = new JButton("Withdraw");
        JButton btnDeposit = new JButton("Deposit");
        JButton btnTransfer = new JButton("Transfer");
        JButton btnBalance = new JButton("Check Balance");
        JButton btnHistory = new JButton("Transaction History");
        JButton btnQuit = new JButton("Quit");

        // Action Listeners
        btnHistory.addActionListener(e -> {
            String history = bankOps.getTransactionHistory();
            JOptionPane.showMessageDialog(this, history, "Transaction History", JOptionPane.INFORMATION_MESSAGE);
        });

        btnWithdraw.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter amount to withdraw:");
            if (input != null && !input.trim().isEmpty()) {
                try {
                    double amount = Double.parseDouble(input);
                    String result = bankOps.withdraw(amount);
                    JOptionPane.showMessageDialog(this, result);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid amount format.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnDeposit.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter amount to deposit:");
            if (input != null && !input.trim().isEmpty()) {
                try {
                    double amount = Double.parseDouble(input);
                    String result = bankOps.deposit(amount);
                    JOptionPane.showMessageDialog(this, result);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid amount format.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnTransfer.addActionListener(e -> {
            String targetAccount = JOptionPane.showInputDialog(this, "Enter receiver account number:");
            if (targetAccount != null && !targetAccount.trim().isEmpty()) {
                String input = JOptionPane.showInputDialog(this, "Enter amount to transfer:");
                if (input != null && !input.trim().isEmpty()) {
                    try {
                        double amount = Double.parseDouble(input);
                        String result = bankOps.transfer(targetAccount, amount);
                        JOptionPane.showMessageDialog(this, result);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Invalid amount format.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        btnBalance.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Current Balance: $" + bankOps.checkBalance(), "Balance", JOptionPane.INFORMATION_MESSAGE);
        });

        btnQuit.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Thank you for using the ATM System. Have a great day!");
            System.exit(0);
        });

        gridPanel.add(btnWithdraw);
        gridPanel.add(btnDeposit);
        gridPanel.add(btnTransfer);
        gridPanel.add(btnBalance);
        gridPanel.add(btnHistory);
        gridPanel.add(btnQuit);

        panel.add(gridPanel, BorderLayout.CENTER);

        return panel;
    }
}
