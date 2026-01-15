package org.example.services;

import org.example.model.Budget;
import org.example.model.Category;
import org.example.model.Expense;
import org.example.rules.LowRemainingBalanceRule;
import org.example.rules.CategoryBudgetExceededRule;
import org.example.rules.TotalBudgetExceededRule;
import org.example.ui.NotificationManager;
import org.example.ui.NotificationService;

import java.io.IOException;
import java.util.List;

/*
    ExpenseManager class is responsible must functional logic such as
    add, delete, update datails related to categories, expenses
 */
public class ExpenseManager {

    private Budget budget;
    private List<Budget> allBudgets;
    private FileStorageService storageService;

    // Creating an object for notification manager to connect the rule based logic to notifications
    private NotificationManager notificationManager = new NotificationManager();

    // Expense Manager Constructor which takes an existing budget
    public ExpenseManager(Budget budget, List<Budget> allBudgets) {
        if (budget == null) {
            throw new IllegalArgumentException("Budget cannot be null");
        }
        this.budget = budget;
        this.allBudgets = allBudgets;
        this.storageService = new FileStorageService();
    }

    // return the budget details
    public Budget getBudget() {
        return budget;
    }

    // Check if the category exist and if so return it or return null
    public Category findCategory(String categoryName) {
        if (categoryName == null || categoryName.isBlank()) return null;
        for (Category c : budget.getCategories()) {
            if (c.getName().equalsIgnoreCase(categoryName)) {
                return c;
            }
        }
        return null;
    }

    // Check if the expenses exist and if so return it or return null
    public Expense findExpense(Category category, String expenseName) {
        if (category == null || expenseName == null || expenseName.isBlank()) return null;
        for (Expense exp : category.getExpenses()) {
            if (exp.getExpenseName() != null &&
                    exp.getExpenseName().equalsIgnoreCase(expenseName)) {
                return exp;
            }
        }
        return null;
    }

    // Rule Check - Checks if the rules such as exceed budget, exceed notification remaminngs
    // or exceed category cost
    private void checkRules() {

        // Create a category exceed object
        CategoryBudgetExceededRule categoryRule = new CategoryBudgetExceededRule("Category Exceeded");

        // Check if the category exists and is over the budget, then call the showwarning in Notificaion Service class
        String categoryMsg = categoryRule.evaluate(budget);
        if (categoryMsg != null) {
            for (Category c : budget.getCategories()) {
                if (c.isOverBudget()) {
                    if (notificationManager.shouldNotifyCategory(c.getName(), c.getTotalSpent())) {
                        NotificationService.showWarning(categoryMsg);
                    }
                }
            }
        }

        // Create a total budget exceed object
        TotalBudgetExceededRule totalRule = new TotalBudgetExceededRule("Total Budget Exceeded");

        // If any category excced the budget then show a notification
        String totalMsg = totalRule.evaluate(budget);
        if (totalMsg != null) {
            if (notificationManager.shouldNotifyTotalBudget(budget.getTotalSpent())) {
                NotificationService.showWarning(totalMsg);
            }
        }

        // Create a low remaning budget object
        LowRemainingBalanceRule lowRule = new LowRemainingBalanceRule("Low Balance",
                budget.getNotifyThresholdPercentage()
        );

        // If any budget exceed to remaninng threshold show a notification
        String lowMsg = lowRule.evaluate(budget);
        if (lowMsg != null && notificationManager.shouldNotifyLowBalance()) {
            NotificationService.showWarning(lowMsg);
        }
    }

    // This is the method that is used to call when new expense is being added
    public void recordExpense(String categoryName,
                              String expenseName,
                              double amount,
                              double allocatedBudget,
                              String expenseDescription) {

        // These are validations when adding an expense
        if (categoryName == null || categoryName.isBlank())
            throw new IllegalArgumentException("Category name cannot be empty");

        if (expenseName == null || expenseName.isBlank())
            throw new IllegalArgumentException("Expense name cannot be empty");

        if (amount <= 0)
            throw new IllegalArgumentException("Amount must be positive");

        if (allocatedBudget < 0)
            throw new IllegalArgumentException("Allocated budget cannot be negative");

        // If the category does not exist create new categry
        Category category = findCategory(categoryName);
        if (category == null) {
            category = new Category(categoryName, allocatedBudget);
            budget.addCategory(category);
        }

        // If expense exist it will not add that expense to te system
        for (Expense exp : category.getExpenses()) {
            if (exp.getExpenseName() != null && exp.getExpenseName().equalsIgnoreCase(expenseName)) {
                System.out.println("Expense Already Exist");
                return;
            }
        }

        // If all validations are clear a new expnse will be created
        Expense expense = new Expense(amount, expenseName, expenseDescription);
        category.addExpense(expense);

        // Save the data and check the rules for notication
        save();
        checkRules();
    }

    // Remove the expenses if the expense exist
    public boolean removeExpense(String categoryName, String expenseName) {
        Category category = findCategory(categoryName);
        if (category == null) return false;

        Expense expense = findExpense(category, expenseName);
        if (expense == null) return false;

        // remove the exoense and save the details to the .csv
        category.getExpenses().remove(expense);
        save();
        return true;
    }

    // Remove the category
    public boolean removeCategory(String categoryName) {
        Category category = findCategory(categoryName);
        if (category == null) return false;

        // If the expense exist then remove the category and save that
        budget.getCategories().remove(category);
        save();
        return true;
    }

    // If the expense changed update the expenses
    public boolean updateExpense(String categoryName, String expenseName, String newName,
                                 double newAmount, String newDescription) {

        // First find the category
        Category category = findCategory(categoryName);
        if (category == null) return false;

        // Find the expense in that category
        Expense expense = findExpense(category, expenseName);
        if (expense == null) return false;

        // Do some validations before updating
        if (newName != null && !newName.isBlank()) {
            expense.changeExpenseName(newName);
        }
        if (newAmount > 0) {
            expense.changeAmount(newAmount);
        }
        if (newDescription != null) {
            expense.changeDescription(newDescription);
        }

        // Once validated save and check rules
        save();
        checkRules();
        return true;
    }

    // Update the category
    public boolean updateCategory(String categoryName, String newName, double newAllocatedBudget) {

        Category category = findCategory(categoryName);
        if (category == null) return false;

        if (newName != null && !newName.isBlank()) {
            category.changeCategoryName(newName);
        }
        if (newAllocatedBudget > 0) {
            category.changeAllocatedBudget(newAllocatedBudget);
        }

        save();
        checkRules();
        return true;
    }

    // Save the details in the .csv file throgu this method which is connected to the saveAllBudget in the storageService
    private void save() {
        try {
            storageService.saveAllBudgets(allBudgets);
        } catch (IOException e) {
            System.out.println("Failed to save data");
        }
    }
}
