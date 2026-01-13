package org.example.services;

import org.example.model.Budget;
import org.example.model.Category;
import org.example.model.Expense;

public class ExpenseManager {

    private Budget budget;

    // Expense Manager Constructor which takes an existing budget
    public ExpenseManager(Budget budget) {
        if (budget == null) {
            throw new IllegalArgumentException("Budget cannot be null");
        }
        this.budget = budget;
    }

    public Category findCategory(String categoryName) {
        // categoryName cannot be null or empty
        if (categoryName == null || categoryName.isBlank()) {
            return null;
        }

        // Check if the category already exist
        // Loop through the category list in the budget and check
        for (Category c : budget.getCategories()) {
            if (c.getName().equalsIgnoreCase(categoryName)) {
                return c;
            }
        }

        return null;
    }

    // Return the budget
    public Budget getBudget(){
        return budget;
    }

    // Check if the expense exists in a specific category
    public Expense findExpense(Category category, String expenseName) {
        // Check if category or expenseName cannot be null/empty
        if (category == null || expenseName == null || expenseName.isBlank()) {
            return null;
        }

        // Loop through the expenses in category and find the expense
        for (Expense exp : category.getExpenses()) {
            if (exp.getExpenseName() != null && exp.getExpenseName().equalsIgnoreCase(expenseName)) {
                return exp;
            }
        }

        return null;
    }


    // This is the method that is used to call when new expense is being added
    public void recordExpense(String categoryName, String expenseName, double amount,
                              double allocatedBudget, String expenseDescription) {

        // Names cannot be null or blank which will raise an exception
        if (categoryName == null || categoryName.isBlank()) {
            throw new IllegalArgumentException("Category name cannot be empty");
        }
        if (expenseName == null || expenseName.isBlank()) {
            throw new IllegalArgumentException("Expense name cannot be empty");
        }

        // Amounts must be positive
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (allocatedBudget < 0) {
            throw new IllegalArgumentException("Allocated budget cannot be negative");
        }

        // Check if the category already exist
        Category category = findCategory(categoryName);

        // If category does not exist create a new Category and add to the budget
        if (category == null) {
            category = new Category(categoryName, allocatedBudget);
            budget.addCategory(category);
        }

        // Check if the expense already exist
        boolean expenseExist = false;

        for(Expense exp : category.getExpenses()){
            if (exp.getExpenseName() != null && exp.getExpenseName().equalsIgnoreCase(expenseName)) {
                expenseExist = true;
                break;
            }
        }

        /* if expense already exist then display a message
         else create a new expense and
         add the new expense to the category */
        if (expenseExist) {
            System.out.println("Expense Already Exist");
        }
        else{
            Expense expense = new Expense(amount, expenseName, expenseDescription);
            category.addExpense(expense);
        }
    }

    /*
        Remove the expense if expense exist in specific category and return true
        if not return false
     */
    public boolean removeExpense(String categoryName, String expenseName) {
        // category and expense names cannot be null or empty
        if (categoryName == null || categoryName.isBlank() || expenseName == null || expenseName.isBlank()) {
            System.out.println("Category name or expense name is invalid");
            return false;
        }

        Category category = findCategory(categoryName);
        if (category == null) return false;

        Expense expenseToRemove = findExpense(category, expenseName);
        if (expenseToRemove == null) return false;

        category.getExpenses().remove(expenseToRemove);
        return true;
    }

    /*
        Remove category if it exist and return true
        if not return false
     */
    public boolean removeCategory(String categoryName) {
        // category name cannot be null or empty
        if (categoryName == null || categoryName.isBlank()) {
            System.out.println("Category name is invalid");
            return false;
        }

        Category category = findCategory(categoryName);
        if (category == null) return false;

        budget.getCategories().remove(category);
        return true;
    }


    // Method used to update the expense related data
    public boolean updateExpense(String categoryName, String expenseName,
                                 String newName, double newAmount, String newDescription) {

        // category and expense names cannot be null or empty
        if (categoryName == null || categoryName.isBlank() || expenseName == null || expenseName.isBlank()) {
            System.out.println("Category name or expense name is invalid");
            return false;
        }

        Category category = findCategory(categoryName);
        if (category == null) return false;

        Expense expense = findExpense(category, expenseName);
        if (expense == null) return false;

        // Check if the name exists in the category
        if (newName != null && !newName.isBlank() && !newName.equalsIgnoreCase(expenseName)) {

            // Iterate through the expenses in the category
            for (Expense e : category.getExpenses()) {
                if (e.getExpenseName().equalsIgnoreCase(newName)) {
                    System.out.println("Another expense with this name already exists");
                    return false;
                }
            }
            expense.changeExpenseName(newName);
        }

        // If newAmount and newDescription is valid then update the values
        if (newAmount > 0) {
            expense.changeAmount(newAmount);
        }
        if (newDescription != null) {
            expense.changeDescription(newDescription);
        }

        return true;
    }


    // Method used to update the category related data
    public boolean updateCategory(String categoryName, String newName, double newAllocatedBudget) {
        // category name cannot be null or empty
        if (categoryName == null || categoryName.isBlank()) {
            System.out.println("Category name is invalid");
            return false;
        }

        Category category = findCategory(categoryName);
        if (category == null) return false;

        // Check if the category exists if not change the name
        if (newName != null && !newName.isBlank() && !newName.equalsIgnoreCase(categoryName)) {
            for (Category c : budget.getCategories()) {
                if (c.getName().equalsIgnoreCase(newName)) {
                    System.out.println("Another category with this name already exists");
                    return false;
                }
            }
            category.changeCategoryName(newName);
        }

        // Check if the new allocated budget is valid if so change the budget
        if (newAllocatedBudget > 0) {
            category.changeAllocatedBudget(newAllocatedBudget);
        }

        return true;
    }

}
