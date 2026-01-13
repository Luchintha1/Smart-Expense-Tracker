package org.example.ui;

import org.example.model.Category;
import org.example.model.Expense;
import org.example.services.ExpenseManager;

import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CategoryViewFrame extends JFrame {

    private Category category;
    private ExpenseManager expenseManager;

    private JTable table;
    private DefaultTableModel tableModel;

    public CategoryViewFrame(Category category, ExpenseManager expenseManager) {

        this.category = category;
        this.expenseManager = expenseManager;

        setTitle("Category - " + category.getName());
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initUI();
        loadExpenses();
    }

    private void initUI() {

        tableModel = new DefaultTableModel(
                new String[]{"Expense", "Amount", "Description"}, 0
        ) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return true;
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // 🔥 SAVE EXPENSE EDITS
        tableModel.addTableModelListener(e -> {
            if (e.getType() != TableModelEvent.UPDATE) return;

            int row = e.getFirstRow();
            Expense oldExpense = category.getExpenses().get(row);

            String oldName = oldExpense.getExpenseName();
            String newName = tableModel.getValueAt(row, 0).toString();
            double newAmount = Double.parseDouble(
                    tableModel.getValueAt(row, 1).toString()
            );
            String newDesc = tableModel.getValueAt(row, 2).toString();

            expenseManager.updateExpense(
                    category.getName(),
                    oldName,
                    newName,
                    newAmount,
                    newDesc
            );

            loadExpenses();
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton deleteBtn = new JButton("🗑 Delete Expense");
        deleteBtn.addActionListener(e -> deleteExpense());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(deleteBtn);

        add(bottom, BorderLayout.SOUTH);
    }

    private void loadExpenses() {
        tableModel.setRowCount(0);
        for (Expense e : category.getExpenses()) {
            tableModel.addRow(new Object[]{
                    e.getExpenseName(),
                    e.getAmount(),
                    e.getDescription()
            });
        }
    }

    private void deleteExpense() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an expense first");
            return;
        }

        String expenseName = tableModel.getValueAt(row, 0).toString();
        expenseManager.removeExpense(category.getName(), expenseName);
        loadExpenses();
    }
}
