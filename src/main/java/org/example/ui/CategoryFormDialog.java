package org.example.ui;

import org.example.model.Category;
import org.example.services.ExpenseManager;

import javax.swing.*;
import java.awt.*;

public class CategoryFormDialog extends JDialog {

    private JTextField nameField;
    private JTextField allocatedField;
    private ExpenseManager expenseManager;
    private BudgetViewFrame parentFrame;

    public CategoryFormDialog(Frame parent,
                              ExpenseManager expenseManager,
                              BudgetViewFrame parentFrame) {

        super(parent, "Add Category", true);
        this.expenseManager = expenseManager;
        this.parentFrame = parentFrame;

        setSize(380, 220); // ✅ better size
        setLocationRelativeTo(parent);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        initUI();
    }

    private void initUI() {

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Category Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Category Name:"), gbc);

        gbc.gridx = 1;
        nameField = new JTextField(15);
        formPanel.add(nameField, gbc);

        // Allocated Budget
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Allocated Budget:"), gbc);

        gbc.gridx = 1;
        allocatedField = new JTextField(15);
        formPanel.add(allocatedField, gbc);

        add(formPanel, BorderLayout.CENTER);

        // ===== BUTTON PANEL =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveBtn = new JButton("Save");

        saveBtn.addActionListener(e -> saveCategory());

        buttonPanel.add(saveBtn);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // ===== LOGIC (UNCHANGED) =====
    private void saveCategory() {
        try {
            String name = nameField.getText().trim();
            double allocated = Double.parseDouble(allocatedField.getText().trim());

            if (name.isEmpty() || allocated <= 0) {
                throw new IllegalArgumentException();
            }

            // 👇 Category is created here
            Category category = new Category(name, allocated);

            // 👇 Add directly to budget
            expenseManager.getBudget().addCategory(category);

            // 👇 Refresh table in parent frame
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
