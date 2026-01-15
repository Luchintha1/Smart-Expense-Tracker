package org.example.services;

import org.example.model.Budget;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/*
    This class is reposnbile for managing the budget, such as create and delete the budget
 */

public class BudgetManager {

    /*
        List is created to display the budgets fetched from a list
        that store list data from saved file
     */
    private List<Budget> budgets = new ArrayList<>();
    private FileStorageService storageService = new FileStorageService();

    /*
        Constructor - load the budget details
     */
    public BudgetManager() {
        try {
            budgets = storageService.loadAllBudgets();
        } catch (IOException e) {
            System.out.println("No saved data found. Starting fresh.");
        }
    }

    // Method to add budgets and then use the save method
    public void addBudget(Budget budget) {
        budgets.add(budget);
        save();
    }

    // Method to delete budgets and then use the save method
    public void deleteBudget(Budget budget) {
        budgets.remove(budget);
        save();
    }

    // Return all the budgets in the list
    public List<Budget> getBudgets() {
        return budgets;
    }

    // MEthod used to save the budget details in a .csv file to preserve the data
    private void save() {
        try {
            storageService.saveAllBudgets(budgets);
        } catch (IOException e) {
            System.out.println("Failed to save budgets");
        }
    }
}
