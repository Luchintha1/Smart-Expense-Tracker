package org.example.ui;

// Use Java Swing Libraries
// Import those libraries
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    // Main function that creates the UI Panel
    public MainFrame() {
        setTitle("Smart Expense Tracker");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Set the budget list to the left side of the main panel
        add(new BudgetListPanel(), BorderLayout.WEST);

        // Selected budget details will be displayed in this layout
        add(new JLabel("Select a budget to view details", SwingConstants.CENTER),
                BorderLayout.CENTER);
    }
}
