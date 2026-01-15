package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Category {

    // All the variables belonging to the category class
    private String name;
    private double allocatedBudget;
    private List<Expense> expenses;

    // Constructor of he Category class
    public Category(String name, double allocatedBudget) {
        this.name = name;
        this.allocatedBudget = allocatedBudget;
        this.expenses = new ArrayList<>();
    }

    // Return the name of the category
    public String getName() {
        return name;
    }

    // Return the allocated budget to the category
    public double getAllocatedBudget() {
        return allocatedBudget;
    }

    // Return the list of expenses related to the category
    public List<Expense> getExpenses() {
        return expenses;
    }

    // Method that allow to add new expenses
    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    // Method that calculate the total expenses related to the
    // category - which is calculated throguh expenses list
    public double getTotalSpent() {
        double totalExpenses = 0.0;
        for(Expense expense : expenses){
            totalExpenses += expense.getAmount();
        }

        return totalExpenses;
    }

    // Check if the cateogry is over the allocated budget to that category
    public boolean isOverBudget() {
        if (getTotalSpent() > this.allocatedBudget){
            return true;
        }
        else{
            return false;
        }
    }

    // Change the category name
    public void changeCategoryName(String newCategoryName) {
        this.name = newCategoryName;
    }

    // Change the allocated Budget
    public void changeAllocatedBudget(double newAllocatedBudget) {
        this.allocatedBudget = newAllocatedBudget;
    }
}
