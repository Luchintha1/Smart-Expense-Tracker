package org.example.rules;

import org.example.model.Budget;

// Use the interface and add new methods So every rule class have a base abstract class
public abstract class AbstractRecommendationRule implements RecommendationRule {

    protected String ruleName;

    protected AbstractRecommendationRule(String ruleName) {
        this.ruleName = ruleName;
    }

    // Used to calculate the common
    protected double usedPercentageCalculator(Budget budget) {
        return (budget.getTotalSpent() / budget.getAvailableAmount()) * 100;
    }

    // Common method to all the rule classes
    public abstract String getRuleDescription();
}

