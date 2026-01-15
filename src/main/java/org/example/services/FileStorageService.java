package org.example.services;

import org.example.model.Budget;
import org.example.model.Category;
import org.example.model.Currency;
import org.example.model.Expense;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/*
    FileStorageService class is responsbile for saving and loading all budget, category and expense
    details into csv files
 */
public class FileStorageService {

    // File names used to store data
    private static final String BUDGET_FILE = "budgets.csv";
    private static final String CATEGORY_FILE = "categories.csv";
    private static final String EXPENSE_FILE = "expenses.csv";


    // This method is used to save all budgets
    // It calls the save methods for budgets, categories and expenses
    public void saveAllBudgets(List<Budget> budgets) throws IOException {
        saveBudgets(budgets);
        saveCategories(budgets);
        saveExpenses(budgets);
    }

    // Save only the budget level details into budgets.csv
    private void saveBudgets(List<Budget> budgets) throws IOException {

        // Added Error Handling
        try (PrintWriter writer = new PrintWriter(new FileWriter(BUDGET_FILE))) {
            for (Budget b : budgets) {
                writer.println(
                        b.getName() + "," + b.getAvailableAmount() + "," + b.getStartDate() + "," +
                                b.getEndDate() + "," + b.getCurrency().name() + "," + b.getNotifyThresholdPercentage()
                );
            }
        }
    }

    // Save all categories that belongs to each budget
    // Budget name is also saved to maintain the relationship
    private void saveCategories(List<Budget> budgets) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CATEGORY_FILE))) {
            for (Budget b : budgets) {
                for (Category c : b.getCategories()) {
                    writer.println(
                            b.getName() + "," + c.getName() + "," + c.getAllocatedBudget()
                    );
                }
            }
        }
    }

    // Save all expenses related to each category and budget
    // This helps to rebuild the full structure when loading
    private void saveExpenses(List<Budget> budgets) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(EXPENSE_FILE))) {
            for (Budget b : budgets) {
                for (Category c : b.getCategories()) {
                    for (Expense e : c.getExpenses()) {
                        writer.println(
                                b.getName() + "," + c.getName() + "," + e.getExpenseName() + "," +
                                        e.getAmount() + "," + e.getDescription() + "," + e.getExpenseDate()
                        );
                    }
                }
            }
        }
    }

    // This method loads all budgets, categories and expenses
    // and recreate the object structure from csv files
    public List<Budget> loadAllBudgets() throws IOException {
        List<Budget> budgets = new ArrayList<>();

        // Load Budgets from budgets.csv - This is used to load the details to the UI
        try (BufferedReader br = new BufferedReader(new FileReader(BUDGET_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");

                // Add the details to th budget object when creating the object
                Budget budget = new Budget(d[0], Double.parseDouble(d[1]), LocalDate.parse(d[2]), LocalDate.parse(d[3]),
                        Currency.valueOf(d[4]), new ArrayList<>(), Double.parseDouble(d[5])
                );

                budgets.add(budget);
            }
        }

        // Load Categories and attach them to correct budget
        try (BufferedReader br = new BufferedReader(new FileReader(CATEGORY_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");

                Budget budget = findBudget(budgets, details[0]);

                // If budget not null create category objects
                if (budget != null) {
                    budget.addCategory(new Category(details[1], Double.parseDouble(details[2])));
                }
            }
        }

        // Load Expenses and attach them to correct category and budget
        try (BufferedReader br = new BufferedReader(new FileReader(EXPENSE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");

                Budget budget = findBudget(budgets, details[0]);
                if (budget == null) continue;

                Category category = findCategory(budget, details[1]);
                if (category == null) continue;

                Expense expense = new Expense(Double.parseDouble(details[3]), details[2], details[4]);

                category.addExpense(expense);
            }
        }

        return budgets;
    }

    // Find the budget by name from the list
    private Budget findBudget(List<Budget> budgets, String name) {
        for (Budget b : budgets) {
            if (b.getName().equalsIgnoreCase(name)) return b;
        }
        return null;
    }

    // Find the category inside a given budget
    private Category findCategory(Budget budget, String name) {
        for (Category c : budget.getCategories()) {
            if (c.getName().equalsIgnoreCase(name)) return c;
        }
        return null;
    }
}
