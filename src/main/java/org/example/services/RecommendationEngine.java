package org.example.services;

import org.example.model.Budget;
import org.example.rules.RecommendationRule;

import java.util.ArrayList;
import java.util.List;

/*
    This is the base class for recommendation rules
 */

public class RecommendationEngine {

    private List<RecommendationRule> rules = new ArrayList<>();

    public void addRule(RecommendationRule rule) {
        rules.add(rule);
    }

    // Used as evaluate the rule through different rule classes
    public List<String> evaluate(Budget budget) {
        List<String> messages = new ArrayList<>();

        for (RecommendationRule rule : rules) {
            String result = rule.evaluate(budget);
            if (result != null) {
                messages.add(result);
            }
        }
        return messages;
    }
}
