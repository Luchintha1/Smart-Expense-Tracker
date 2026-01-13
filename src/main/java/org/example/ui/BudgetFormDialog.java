package org.example.ui;

import org.example.model.Budget;
import org.example.model.Currency;
import org.example.services.BudgetManager;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class BudgetFormDialog extends JDialog {

    private BudgetManager budgetManager;
    private BudgetListPanel budgetListPanel;

    private JTextField nameField;
    private JTextField incomeField;
    private JTextField startDateField;
    private JTextField endDateField;
    private JTextField thresholdField;
    private JComboBox<Currency> currencyBox;

    public BudgetFormDialog(
            Frame parent,
            BudgetManager budgetManager,
            BudgetListPanel budgetListPanel
    ) {
        super(parent, "Create Budget", true);
        this.budgetManager = budgetManager;
        this.budgetListPanel = budgetListPanel;

        setSize(400, 360);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        initUI();
    }

    private void initUI() {

        JPanel form = new JPanel(new GridLayout(7, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        nameField = new JTextField();
        incomeField = new JTextField();
        startDateField = new JTextField("YYYY-MM-DD");
        endDateField = new JTextField("YYYY-MM-DD");
        thresholdField = new JTextField("20");
        currencyBox = new JComboBox<>(Currency.values());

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

        form.add(new JLabel("Notify Threshold (%):"));
        form.add(thresholdField);

        JButton saveButton = new JButton("Save Budget");
        saveButton.addActionListener(e -> saveBudget());

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.add(saveButton);

        add(form, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private void saveBudget() {

        try {
            String name = nameField.getText().trim();
            double income = Double.parseDouble(incomeField.getText().trim());
            double threshold = Double.parseDouble(thresholdField.getText().trim());

            if (threshold < 0 || threshold > 100) {
                throw new IllegalArgumentException("Threshold must be 0–100");
            }

            LocalDate startDate = LocalDate.parse(startDateField.getText().trim());
            LocalDate endDate = LocalDate.parse(endDateField.getText().trim());
            Currency currency = (Currency) currencyBox.getSelectedItem();

            Budget budget = new Budget(
                    name,
                    income,
                    startDate,
                    endDate,
                    currency,
                    new ArrayList<>(),
                    threshold
            );

            budgetManager.addBudget(budget);
            budgetListPanel.refreshBudgetList();

            JOptionPane.showMessageDialog(
                    this,
                    "Budget created successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid values.\nThreshold must be between 0 and 100.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
