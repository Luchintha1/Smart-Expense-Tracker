package org.example.ui;

import org.example.model.Budget;
import org.example.model.Currency;
import org.example.services.BudgetManager;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;

/*
    BudgetFormDialog class is responsbile for
    creating a popup form to add new budget details
    This dialog takes user input and create a new budget
 */
public class BudgetFormDialog extends JDialog {

    private BudgetManager budgetManager;
    private BudgetListPanel budgetListPanel;

    // Text fields used to get user inputs
    private JTextField nameField;
    private JTextField incomeField;
    private JTextField startDateField;
    private JTextField endDateField;
    private JTextField thresholdField;

    // Dropdown to select currency
    private JComboBox<Currency> currencyBox;

    // Constructor which takes parent frame and required managers
    public BudgetFormDialog(Frame parent, BudgetManager budgetManager, BudgetListPanel budgetListPanel
    ) {
        super(parent, "Create Budget", true);
        this.budgetManager = budgetManager;
        this.budgetListPanel = budgetListPanel;

        // Set dialog size and layout
        setSize(400, 360);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        initUI();
    }

    // Initialize all UI components inside the dialog
    private void initUI() {

        // Main form panel with grid layout
        JPanel form = new JPanel(new GridLayout(7, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Initializing input fields
        nameField = new JTextField();
        incomeField = new JTextField();
        startDateField = new JTextField("YYYY-MM-DD");
        endDateField = new JTextField("YYYY-MM-DD");
        thresholdField = new JTextField("20");
        currencyBox = new JComboBox<>(Currency.values());

        // Adding labels and fields to the form
        form.add(new JLabel("Budget Name:"));
        form.add(nameField);

        form.add(new JLabel("Income:"));
        form.add(incomeField);

        form.add(new JLabel("Currency:"));
        form.add(currencyBox);

        form.add(new JLabel("Start Date:"));
        form.add(startDateField);

        form.add(new JLabel("End Date:"));
        form.add(endDateField);

        form.add(new JLabel("Remaining Notify Threshold (%):"));
        form.add(thresholdField);

        // Save button to create budget
        JButton saveButton = new JButton("Save Budget");
        saveButton.addActionListener(e -> saveBudget());

        // Footer panel to hold save button
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.add(saveButton);

        // Add panels to dialog
        add(form, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    // This method is called when save button is clicked
    // It validates inputs and creates a new budget
    private void saveBudget() {

        try {
            // Get values from input fields
            String name = nameField.getText().trim();
            double income = Double.parseDouble(incomeField.getText().trim());
            double threshold = Double.parseDouble(thresholdField.getText().trim());

            // Validate threshold value
            if (threshold < 0 || threshold > 100) {
                throw new IllegalArgumentException("Threshold must be 0–100");
            }

            // Parse dates from text fields
            LocalDate startDate = LocalDate.parse(startDateField.getText().trim());
            LocalDate endDate = LocalDate.parse(endDateField.getText().trim());
            Currency currency = (Currency) currencyBox.getSelectedItem();

            // Check if start date is after end date
            if (startDate.isAfter(endDate)) {
                throw new IllegalArgumentException("Start Date must be after End Date");
            }

            // Create new budget object
            Budget budget = new Budget(name, income, startDate, endDate, currency, new ArrayList<>(), threshold);

            // Add budget and refresh the list panel
            budgetManager.addBudget(budget);
            budgetListPanel.refreshBudgetList();

            // Show success message
            JOptionPane.showMessageDialog(this, "Budget created successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE
            );

            // Close the dialog
            dispose();

        } catch (Exception ex) {
            // Show error message if inputs are invalid
            JOptionPane.showMessageDialog(this,
                    "Please enter valid values.\nThreshold must be between 0 and 100.", "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
