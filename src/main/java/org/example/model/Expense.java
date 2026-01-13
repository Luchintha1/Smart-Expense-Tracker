package org.example.model;

import java.time.LocalDate;

public class Expense {

    // These are attributes related to the expense class
    private double amount;
    private String expenseName;
    private LocalDate expenseDate;
    private String description;

    // Expense Constructor which allow set values intially
    public Expense(double amount, String expenseName, String description) {
        this.amount = amount;
        this.expenseName = expenseName;
        this.expenseDate = LocalDate.now();
        this.description = description;
    }

    // Return the amount related to the expense
    public double getAmount() {
        return this.amount;
    }

    // Return the expenseName
    public String getExpenseName(){
        return this.expenseName;
    }

    // Return the Expense Date
    public LocalDate getExpenseDate() {
        return this.expenseDate;
    }

    // Return the Expense Description
    public String getDescription() {
        return this.description;
    }

    // Method allow to change the initial expense amount
    public void changeAmount(double newAmount){
        this.amount = newAmount;
    }

    // Method allow to change the initial name
    public void changeExpenseName(String newExpenseName){
        this.expenseName = newExpenseName;
    }

    // Method allow to change the initial description
    public void changeDescription(String newDescription){
        this.description = newDescription;
    }
}
