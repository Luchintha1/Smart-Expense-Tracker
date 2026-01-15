package org.example.ui;

import org.example.model.Category;
import org.example.services.ExpenseManager;

import javax.swing.*;
import java.awt.*;

/*
    ExpenseFormDialog class is responsbile for adding a new expense to a selected category
 */
public class ExpenseFormDialog extends JDialog {

    private ExpenseManager expenseManager;
    private BudgetViewFrame parent;

    private JComboBox<String> categoryBox;
    private JTextField nameField;
    private JTextField amountField;
    private JTextField descriptionField;

    // Constructor which takes owner frame and managers
    public ExpenseFormDialog(Frame owner,
                             ExpenseManager expenseManager,
                             BudgetViewFrame parent) {
        super(owner, "Add Expense", true);
        this.expenseManager = expenseManager;
        this.parent = parent;

        // Set dialog properties
        setSize(350, 280);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));

        initUI();
    }

    // Initialize UI components
    private void initUI() {
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        categoryBox = new JComboBox<>();
        for (Category c : expenseManager.getBudget().getCategories()) {
            categoryBox.addItem(c.getName());
        }

        nameField = new JTextField();
        amountField = new JTextField();
        descriptionField = new JTextField();

        form.add(new JLabel("Category:"));
        form.add(categoryBox);
        form.add(new JLabel("Expense Name:"));
        form.add(nameField);
        form.add(new JLabel("Amount:"));
        form.add(amountField);
        form.add(new JLabel("Description:"));
        form.add(descriptionField);

        JButton saveBtn = new JButton("Save Expense");
        saveBtn.addActionListener(e -> saveExpense());

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.add(saveBtn);

        add(form, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    // Save expense to selected category
    private void saveExpense() {
        try {
            String category = (String) categoryBox.getSelectedItem();
            String name = nameField.getText().trim();
            double amount = Double.parseDouble(amountField.getText().trim());
            String desc = descriptionField.getText().trim();

            expenseManager.recordExpense(category, name, amount, 0, desc);

            parent.refreshCategoryTable();
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid expense details",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
