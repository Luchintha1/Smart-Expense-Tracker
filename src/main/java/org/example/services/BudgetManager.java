package org.example.services;

import org.example.model.Budget;
import java.util.ArrayList;
import java.util.List;

public class BudgetManager {

    /* Defines a list of budgets - All the budgets related the app is stored in this list */
    private List<Budget> budgets = new ArrayList<>();

    // Method to add new budget to the list
    public void addBudget(Budget budget) {
        budgets.add(budget);
    }

    // Method to remove budget from the budget list
    public void deleteBudget(Budget budget) {
        budgets.remove(budget);
    }

    // Display the budget list
    public List<Budget> getBudgets() {
        return budgets;
    }
}
