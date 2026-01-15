package org.example.ui;

import org.example.model.Budget;
import org.example.model.Category;
import org.example.services.BudgetManager;
import org.example.services.ExpenseManager;

import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/*
    BudgetViewFrame class is responsbile for displaying details of a selected budget
    It allows user to manage categories and expenses
 */
public class BudgetViewFrame extends JFrame {

    private Budget budget;
    private BudgetManager budgetManager;
    private BudgetListPanel budgetListPanel;
    private ExpenseManager expenseManager;
    private List<Budget> allBudgets;

    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel infoLabel;

    // Constructor which takes selected budget and required managers
    public BudgetViewFrame(Budget budget, BudgetManager budgetManager, BudgetListPanel budgetListPanel,
            List<Budget> allBudgets
    ) {
        this.budget = budget;
        this.budgetManager = budgetManager;
        this.budgetListPanel = budgetListPanel;
        this.allBudgets = allBudgets;

        // Create expense manager using selected budget
        this.expenseManager = new ExpenseManager(budget, allBudgets);

        // Set frame properties
        setTitle("Budget - " + budget.getName());
        setSize(750, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
        loadCategories();
    }

    // Initialize UI components for budget view
    private void initUI() {

        // Label to display income, spent and remaining balance
        infoLabel = new JLabel();
        infoLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        updateInfoLabel();
        add(infoLabel, BorderLayout.NORTH);

        // Table model to display category details
        tableModel = new DefaultTableModel(
                new String[]{"Category", budget.getCurrency().getSymbol() + ' ' + "Allocated",
                        budget.getCurrency().getSymbol() + ' ' + "Spent"}, 0
        ) {
            // Make spent column read only
            @Override
            public boolean isCellEditable(int row, int column) {
                return column != 2;
            }
        };

        // Create table for categories
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Detect double click on category row to open category view
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openCategory();
                }
            }
        });

        // Listen for category edits and save changes
        tableModel.addTableModelListener(e -> {
            if (e.getType() != TableModelEvent.UPDATE) return;

            int row = e.getFirstRow();
            String oldName = budget.getCategories().get(row).getName();
            String newName = tableModel.getValueAt(row, 0).toString();

            double newAllocated;
            try {
                newAllocated = Double.parseDouble(tableModel.getValueAt(row, 1).toString()
                );
            } catch (NumberFormatException ex) {
                refreshCategoryTable();
                return;
            }

            expenseManager.updateCategory(oldName, newName, newAllocated);
            refreshCategoryTable();
        });

        // Add table to center of frame
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons for category and expense operations
        JButton addCategoryBtn = new JButton("Add Category");
        JButton addExpenseBtn = new JButton("Add Expense");
        JButton deleteCategoryBtn = new JButton("Delete Category");
        JButton deleteBudgetBtn = new JButton("Delete Budget");
        deleteBudgetBtn.setForeground(Color.RED);

        // Button actions
        addCategoryBtn.addActionListener(
                e -> new CategoryFormDialog(this, expenseManager, this).setVisible(true)
        );
        addExpenseBtn.addActionListener(
                e -> new ExpenseFormDialog(this, expenseManager, this).setVisible(true)
        );
        deleteCategoryBtn.addActionListener(e -> deleteSelectedCategory());
        deleteBudgetBtn.addActionListener(e -> deleteBudget());

        // Panel to hold all buttons
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(addCategoryBtn);
        buttons.add(addExpenseBtn);
        buttons.add(deleteCategoryBtn);
        buttons.add(deleteBudgetBtn);

        add(buttons, BorderLayout.SOUTH);
    }

    // Open category view when category is selected
    private void openCategory() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Category category = budget.getCategories().get(row);

        CategoryViewFrame frame =
                new CategoryViewFrame(category, expenseManager);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                refreshCategoryTable();
                table.clearSelection();
            }
        });

        frame.setVisible(true);
    }

    // Load all categories into the table
    private void loadCategories() {
        tableModel.setRowCount(0);
        for (Category c : budget.getCategories()) {
            tableModel.addRow(new Object[]{
                    c.getName(),
                    c.getAllocatedBudget(),
                    c.getTotalSpent()
            });
        }
        updateInfoLabel();
    }

    // Refresh category table after changes
    public void refreshCategoryTable() {
        loadCategories();
    }

    // Update the top info label with budget summary
    private void updateInfoLabel() {
        infoLabel.setText(
                "Income: " + budget.getCurrency().getSymbol() + " " + budget.getAvailableAmount()
                        + " | Spent: " + budget.getCurrency().getSymbol() + " " + budget.getTotalSpent()
                        + " | Remaining: " + budget.getCurrency().getSymbol() + " " + budget.getRemainingBalance()
        );
    }

    // Delete selected category from budget
    private void deleteSelectedCategory() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        String name = tableModel.getValueAt(row, 0).toString();
        expenseManager.removeCategory(name);
        refreshCategoryTable();
    }

    // Delete the entire budget
    private void deleteBudget() {
        budgetManager.deleteBudget(budget);
        budgetListPanel.refreshBudgetList();
        dispose();
    }
}
