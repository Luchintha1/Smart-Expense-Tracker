package org.example.rules;

import org.example.model.Budget;
/*
    Class used to notify the user when the total budget is used
 */
public class TotalBudgetExceededRule extends AbstractRecommendationRule {

    protected TotalBudgetExceededRule(String ruleName) {
        super(ruleName);
    }

    /*
        Evaluate the budget and identify total budget is used
        And notify the user
     */
    @Override
    public String evaluate(Budget budget) {
        if (budget.getTotalSpent() > budget.getAvailableAmount()) {
            return "Total budget exceeded! in the budget " + budget.getName();
        }
        return null;
    }

    // Used to add a description to the rule
    @Override
    public String getRuleDescription() {
        return "Rule used to evaluate total budget exceeds";
    }
}
