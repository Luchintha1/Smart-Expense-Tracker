package org.example.ui;

import javax.swing.*;

/*
    NotificationService class is used to
    display warning messages related to
    budget limits and balance issues
 */
public class NotificationService {

    // Show warning popup with given message
    public static void showWarning(String message) {
        JOptionPane.showMessageDialog(
                null,
                message,
                "Budget Warning",
                JOptionPane.WARNING_MESSAGE
        );
    }
}
