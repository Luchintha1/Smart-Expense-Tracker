package org.example.model;

import java.time.LocalDate;
import java.util.List;

public class Budget {

    // All the variables of the Budget Class
    private String name;
    private double availableAmount;
    private LocalDate startDate;
    private LocalDate endDate;
    private Currency currency;
    private List<Category> categories;
    private double notifyThresholdPercentage;

    // Budget class constructor
    public Budget(String name, double availableAmount, LocalDate startDate, LocalDate endDate, Currency currency,
                  List<Category> categories, double notifyThresholdPercentage){
        this.name = name;
        this.availableAmount = availableAmount;
        this.startDate = startDate;
        this.endDate = endDate;
        this.currency = currency;
        this.categories = categories;
        this.notifyThresholdPercentage = notifyThresholdPercentage;
    }

    // Method return the budget name
    public String getName(){
        return this.name;
    }

    // Method return the availableAmount to the budget
    public double getAvailableAmount(){
        return this.availableAmount;
    }

    // Method return the starting date
    public LocalDate getStartDate(){
        return this.startDate;
    }

    // Method return the ending date
    public LocalDate getEndDate(){
        return this.endDate;
    }

    // Method return the currecency used
    public Currency getCurrency(){
        return this.currency;
    }

    // Method return the list if categories
    public List<Category> getCategories(){
        return this.categories;
    }

    // Return the notify Threshold
    public double getNotifyThresholdPercentage() {
        return notifyThresholdPercentage;
    }

    // Allow to rename the budget
    public void renameBudget(String newName){
        this.name = newName;
    }

    // Allow to update the threshold
    public void updateThreshold(double newThreshold){
        this.notifyThresholdPercentage = newThreshold;
    }

    // Method allow update the availableAmount
    public void updateIncome(double newAvailableAmount){
        this.availableAmount = newAvailableAmount;
    }

    // Method allow to add new category
    public void addCategory(Category category){
        this.categories.add(category);
    }

    // Method allow to remove existing category
    public void removeCategory(Category category){
        if(this.categories.contains(category)){
            this.categories.remove(category);
        }
        else{
            System.out.printf(category + " does not exist in the Category List");
        }
    }

    // Method allow to change the currency
    public void changeCurrency(Currency newCurrency){
        this.currency = newCurrency;
    }

    // Method return the total Expenditure
    // by adding all the expenses related to each category
    public double getTotalSpent() {
        double total = 0.0;

        for(Category category : categories ){
            total += category.getTotalSpent();
        }

        return total;
    }

    // Method return the remaining balance
    public double getRemainingBalance() {
        return (this.availableAmount - getTotalSpent());
    }

}
