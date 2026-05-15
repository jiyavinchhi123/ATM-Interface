package com.atm;

import javax.swing.SwingUtilities;

/**
 * The entry point for the ATM application.
 * Manages the initialization of the ATM GUI process.
 */
public class Main {
    public static void main(String[] args) {
        // Create a mock user account for the simulation
        UserAccount user = new UserAccount("user123", "1234", 1000.00);

        // Run the GUI application on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            ATMGui gui = new ATMGui(user);
            gui.setVisible(true);
        });
    }
}
