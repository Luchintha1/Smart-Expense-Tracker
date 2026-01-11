package org.example.rules;

import org.example.model.Budget;

/*
 * Class is used to notify the user when the budget remaining balance is getting low
 */
public class LowRemainingBalanceRule extends AbstractRecommendationRule {

    private double thresholdPercentage;

    // Check if the thresholdPercentage is between 0 and 100
    public LowRemainingBalanceRule(String ruleName, double thresholdPercentage) {
        super(ruleName);
        this.thresholdPercentage = thresholdPercentage;
    }

    // Common method used to evaluate the remaining budget
    @Override
    public String evaluate(Budget budget) {
        double remainingPercentage = (budget.getRemainingBalance() / budget.getAvailableAmount()) * 100;

        if (remainingPercentage <= thresholdPercentage) {
            return "Warning: Remaining balance is below " + thresholdPercentage + "% in budget " + budget.getName();
        }
        return null;
    }

    // Provide the used budget amount
    public double budgetUsedPercentage(Budget budget){
        return usedPercentageCalculator(budget);
    }

    // Used to add a description to the rule
    @Override
    public String getRuleDescription() {
        return "Rule used to evaluate Budget level balance";
    }
}
