package org.example.rules;

import org.example.model.Budget;
import org.example.model.Category;
import org.example.model.Expense;

import java.util.List;

/*
    Class used to check if the category budget exceed
    Whether expenses to that particular rule category exceed allocatedAmount
 */
public class CategoryBudgetExceededRule extends AbstractRecommendationRule {

    public CategoryBudgetExceededRule(String ruleName) {
        super(ruleName);
    }

    /*
        Method that is override from the interface
        Notify the user if any category exceed the limit
     */
    @Override
    public String evaluate(Budget budget) {

        for (Category category : budget.getCategories()) {
            if (category.isOverBudget()) {
                return "Category '" + category.getName() + "' exceeded its budget";
            }
        }
        return null;
    }

    // Used to add a description to the rule
    @Override
    public String getRuleDescription() {
        return "Rule used to evaluate Category level budget exceeds";
    }

}
