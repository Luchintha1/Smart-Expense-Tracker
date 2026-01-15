package org.example.ui;

import org.example.model.Category;
import org.example.services.ExpenseManager;

import javax.swing.*;
import java.awt.*;

/*
    CategoryFormDialog class is responsbile for creating a popup window to add new category
    to the selected budget
 */
public class CategoryFormDialog extends JDialog {

    private JTextField nameField;
    private JTextField allocatedField;
    private ExpenseManager expenseManager;
    private BudgetViewFrame parentFrame;

    // Constructor which takes parent frame and expense manager
    public CategoryFormDialog(Frame parent, ExpenseManager expenseManager, BudgetViewFrame parentFrame) {

        super(parent, "Add Category", true);
        this.expenseManager = expenseManager;
        this.parentFrame = parentFrame;

        // Set dialog properties
        setSize(380, 220);
        setLocationRelativeTo(parent);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        initUI();
    }

    // Initialize UI components
    private void initUI() {

        // Panel to hold form fields
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Category name input
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Category Name:"), gbc);

        gbc.gridx = 1;
        nameField = new JTextField(15);
        formPanel.add(nameField, gbc);

        // Allocated budget input
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Allocated Budget:"), gbc);

        gbc.gridx = 1;
        allocatedField = new JTextField(15);
        formPanel.add(allocatedField, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Panel to hold save button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveBtn = new JButton("Save");

        saveBtn.addActionListener(e -> saveCategory());

        buttonPanel.add(saveBtn);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // Save the category to the budget
    private void saveCategory() {
        try {
            String name = nameField.getText().trim();
            double allocated = Double.parseDouble(allocatedField.getText().trim());

            if (name.isEmpty() || allocated <= 0) {
                throw new IllegalArgumentException();
            }

            // Create new category object
            Category category = new Category(name, allocated);

            // Add category to the budget
            expenseManager.getBudget().addCategory(category);

            // Refresh parent frame table
            parentFrame.refreshCategoryTable();

            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid category data",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
