package org.example.ui;

import javax.swing.*;
import java.awt.*;

public class BudgetViewFrame extends JFrame {

    public BudgetViewFrame(String budgetName) {
        setTitle("Budget: " + budgetName);
        setSize(900, 600);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        add(new ChartsPanel(), BorderLayout.CENTER);

        JButton addCategory = new JButton("➕ Category");
        addCategory.addActionListener(e ->
                new CategoryFormDialog().setVisible(true));

        add(addCategory, BorderLayout.SOUTH);
    }
}
