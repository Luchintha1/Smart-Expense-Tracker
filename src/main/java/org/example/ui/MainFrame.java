package org.example.ui;

import org.example.services.BudgetManager;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private BudgetManager budgetManager;

    public MainFrame() {
        this.budgetManager = new BudgetManager();

        setTitle("Smart Expense Tracker");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(new BudgetListPanel(this, budgetManager), BorderLayout.CENTER);
    }
}
