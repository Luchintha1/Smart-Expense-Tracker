package org.example.ui;

import javax.swing.*;
import java.awt.*;

public class BudgetFormDialog extends JDialog {

    public BudgetFormDialog() {
        setTitle("Create Budget");
        setSize(350, 300);
        setLocationRelativeTo(null);
        setModal(true);

        setLayout(new GridLayout(6, 2, 10, 10));
        add(new JLabel("Budget Name:"));
        add(new JTextField());

        add(new JLabel("Income:"));
        add(new JTextField());

        add(new JLabel("Currency:"));
        add(new JComboBox<>(new String[]{"LKR", "USD", "AUD"}));

        add(new JLabel("Start Date:"));
        add(new JTextField("YYYY-MM-DD"));

        add(new JLabel("End Date:"));
        add(new JTextField("YYYY-MM-DD"));

        JButton save = new JButton("Save");
        add(new JLabel());
        add(save);
    }
}
