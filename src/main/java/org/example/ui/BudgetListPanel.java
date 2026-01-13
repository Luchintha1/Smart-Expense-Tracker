package org.example.ui;

import org.example.model.Budget;
import org.example.services.BudgetManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class BudgetListPanel extends JPanel {

    private BudgetManager budgetManager;
    private JTable table;
    private DefaultTableModel tableModel;

    public BudgetListPanel(Frame parent, BudgetManager budgetManager) {
        this.budgetManager = budgetManager;

        setPreferredSize(new Dimension(320, 0));
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Budgets");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        add(title, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new String[]{"Name", "Allocated Amount", "Spent", "Remaining", "Notify %", "Start Date", "End Date"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(24);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    Budget selectedBudget = budgetManager.getBudgets().get(row);

                    BudgetViewFrame frame =
                            new BudgetViewFrame(selectedBudget, budgetManager, this);

                    frame.addWindowListener(new WindowAdapter() {
                        @Override
                        public void windowClosed(WindowEvent e) {
                            refreshBudgetList();
                            table.clearSelection();
                        }
                    });

                    frame.setVisible(true);
                    table.clearSelection();
                }
            }
        });

        JButton addBudgetBtn = new JButton("➕ Add Budget");
        addBudgetBtn.addActionListener(e ->
                new BudgetFormDialog(parent, budgetManager, this).setVisible(true)
        );

        add(addBudgetBtn, BorderLayout.SOUTH);
    }

    public void refreshBudgetList() {
        tableModel.setRowCount(0);
        for (Budget budget : budgetManager.getBudgets()) {
            tableModel.addRow(new Object[]{
                    budget.getName(),
                    budget.getCurrency().getSymbol() + " " + budget.getAvailableAmount(),
                    budget.getCurrency().getSymbol() + " " + budget.getTotalSpent(),
                    budget.getCurrency().getSymbol() + " " + budget.getRemainingBalance(),
                    budget.getNotifyThresholdPercentage() + "%",
                    budget.getStartDate(),
                    budget.getEndDate()
            });
        }
    }
}
