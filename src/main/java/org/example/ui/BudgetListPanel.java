package org.example.ui;

import javax.swing.*;
import java.awt.*;

public class BudgetListPanel extends JPanel {

    private JList<String> budgetList;

    public BudgetListPanel() {
        setPreferredSize(new Dimension(250, 0));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Budgets"));

        budgetList = new JList<>(new DefaultListModel<>());
        JScrollPane scrollPane = new JScrollPane(budgetList);

        JButton addBudgetBtn = new JButton("➕ Add Budget");
        addBudgetBtn.addActionListener(e ->
                new BudgetFormDialog().setVisible(true));

        add(scrollPane, BorderLayout.CENTER);
        add(addBudgetBtn, BorderLayout.SOUTH);
    }
}
