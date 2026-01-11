package org.example.rules;

import org.example.model.Budget;


// Interface allow to use the  common abstract method
public interface RecommendationRule {

    // Abstract Method Used for every Rule
    // This is used by all the Rule classes to identify when to notify the user
    String evaluate(Budget budget);
}
