package org.example.ui;

import org.example.model.Budget;
import org.example.services.BudgetManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/*
    BudgetListPanel class is responsbile for displaying all budgets in a table format
    It also allows user to select and open a budget
 */
public class BudgetListPanel extends JPanel {

    private BudgetManager budgetManager;
    private JTable table;
    private DefaultTableModel tableModel;

    // Constructor which takes parent frame and budget manager
    public BudgetListPanel(Frame parent, BudgetManager budgetManager) {
        this.budgetManager = budgetManager;

        // Set panel size and layout
        setPreferredSize(new Dimension(320, 0));
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Title label for budget list panel
        JLabel title = new JLabel("Budgets");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        add(title, BorderLayout.NORTH);

        // Table model to hold budget details
        tableModel = new DefaultTableModel(
                new String[]{"Name", "Allocated", "Spent", "Remaining", "Remaining Notify %", "Start Date", "End Date"},
                0
        ) {
            // Disable editing of table cells
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Creating the table using the model
        table = new JTable(tableModel);
        table.setRowHeight(24);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Add table inside scroll pane
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Listener to detect when a budget is selected from table
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0) {

                    // Get the selected budget based on row index
                    Budget selectedBudget = budgetManager.getBudgets().get(row);

                    // Open budget view window for selected budget
                    BudgetViewFrame frame = new BudgetViewFrame(selectedBudget, budgetManager, this,
                            budgetManager.getBudgets());

                    // Refresh list when budget view window is closed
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

        // Button to open budget creation dialog
        JButton addBudgetBtn = new JButton("Add Budget");
        addBudgetBtn.addActionListener(e ->
                new BudgetFormDialog(parent, budgetManager, this).setVisible(true)
        );
        add(addBudgetBtn, BorderLayout.SOUTH);

        // Load all budgets when panel is created
        refreshBudgetList();
    }

    // Refresh the budget list table with updated values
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
