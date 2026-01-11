package org.example.ui;

import javax.swing.*;
import java.awt.*;

public class ExpenseFormDialog extends JDialog {

    public ExpenseFormDialog() {
        setTitle("Add Expense");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setModal(true);

        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Expense Name:"));
        add(new JTextField());

        add(new JLabel("Amount:"));
        add(new JTextField());

        add(new JLabel("Description:"));
        add(new JTextField());

        JButton save = new JButton("Save");
        add(new JLabel());
        add(save);
    }
}
