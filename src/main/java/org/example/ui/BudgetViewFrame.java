package org.example.ui;

import org.example.model.Budget;
import org.example.model.Category;
import org.example.services.BudgetManager;
import org.example.services.ExpenseManager;

import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class BudgetViewFrame extends JFrame {

    private Budget budget;
    private BudgetManager budgetManager;
    private BudgetListPanel budgetListPanel;
    private ExpenseManager expenseManager;

    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel infoLabel;

    public BudgetViewFrame(Budget budget,
                           BudgetManager budgetManager,
                           BudgetListPanel budgetListPanel) {

        this.budget = budget;
        this.budgetManager = budgetManager;
        this.budgetListPanel = budgetListPanel;
        this.expenseManager = new ExpenseManager(budget);

        setTitle("Budget - " + budget.getName());
        setSize(750, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
        loadCategories();
    }

    // ================= UI =================
    private void initUI() {

        infoLabel = new JLabel();
        infoLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        updateInfoLabel();
        add(infoLabel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new String[]{"Category", "Allocated", "Spent"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column != 2; // Spent is read-only
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // 🔥 OPEN CATEGORY
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openCategory();
                }
            }
        });

        // 🔥 SAVE CATEGORY EDITS
        tableModel.addTableModelListener(e -> {
            if (e.getType() != TableModelEvent.UPDATE) return;

            int row = e.getFirstRow();
            String oldName = budget.getCategories().get(row).getName();

            String newName = tableModel.getValueAt(row, 0).toString();
            double newAllocated = Double.parseDouble(
                    tableModel.getValueAt(row, 1).toString()
            );

            expenseManager.updateCategory(oldName, newName, newAllocated);
            refreshCategoryTable();
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton addCategoryBtn = new JButton("➕ Add Category");
        JButton addExpenseBtn = new JButton("➕ Add Expense");
        JButton deleteCategoryBtn = new JButton("🗑 Delete Category");
        JButton deleteBudgetBtn = new JButton("❌ Delete Budget");

        deleteBudgetBtn.setForeground(Color.RED);

        addCategoryBtn.addActionListener(
                e -> new CategoryFormDialog(this, expenseManager, this).setVisible(true)
        );
        addExpenseBtn.addActionListener(
                e -> new ExpenseFormDialog(this, expenseManager, this).setVisible(true)
        );
        deleteCategoryBtn.addActionListener(e -> deleteSelectedCategory());
        deleteBudgetBtn.addActionListener(e -> deleteBudget());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(addCategoryBtn);
        buttons.add(addExpenseBtn);
        buttons.add(deleteCategoryBtn);
        buttons.add(deleteBudgetBtn);

        add(buttons, BorderLayout.SOUTH);
    }

    // ================= OPEN CATEGORY =================
    private void openCategory() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Category category = budget.getCategories().get(row);
        CategoryViewFrame frame = new CategoryViewFrame(category, expenseManager);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                refreshCategoryTable();
                table.clearSelection();
            }
        });

        frame.setVisible(true);
    }

    // ================= DATA =================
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

    public void refreshCategoryTable() {
        loadCategories();
    }

    private void updateInfoLabel() {
        infoLabel.setText(
                "Income: " + budget.getCurrency().getSymbol() + " " + budget.getAvailableAmount()
                        + " | Spent: " + budget.getCurrency().getSymbol() + " " + budget.getTotalSpent()
                        + " | Remaining: " + budget.getCurrency().getSymbol() + " " + budget.getRemainingBalance()
        );
    }

    private void deleteSelectedCategory() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        String name = tableModel.getValueAt(row, 0).toString();
        expenseManager.removeCategory(name);
        refreshCategoryTable();
    }

    private void deleteBudget() {
        budgetManager.deleteBudget(budget);
        budgetListPanel.refreshBudgetList();
        dispose();
    }
}
