package org.example.services;

import org.example.model.Budget;
import org.example.model.Category;

import java.io.FileWriter;
import java.io.IOException;

public class FileStorageService {

    public void saveBudget(Budget budget, String filePath) throws IOException {

        try (FileWriter writer = new FileWriter(filePath)) {

            writer.write("Budget Name: " + budget.getName() + "\n");
            writer.write("Income: " + budget.getAvailableAmount() + "\n");
            writer.write("Currency: " + budget.getCurrency() + "\n");
            writer.write("Period: " + budget.getStartDate()
                    + " to " + budget.getEndDate() + "\n\n");

            for (Category category : budget.getCategories()) {
                writer.write("Category: " + category.getName() + "\n");
                writer.write("Allocated: " + category.getAllocatedBudget() + "\n");
                writer.write("Spent: " + category.getTotalSpent() + "\n\n");
            }
        }
    }
}
