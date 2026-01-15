package org.example.ui;

import org.example.services.BudgetManager;

import javax.swing.*;
import java.awt.*;

/*
    MainFrame class is the starting point
    of the application UI. It holds the
    main window and loads the budget list
 */
public class MainFrame extends JFrame {

    private BudgetManager budgetManager;

    // Constructor to setup main application window
    public MainFrame() {
        this.budgetManager = new BudgetManager();

        // Set main frame properties
        setTitle("Smart Expense Tracker");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Load budget list panel
        add(new BudgetListPanel(this, budgetManager), BorderLayout.CENTER);
    }
}
