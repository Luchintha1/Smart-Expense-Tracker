package org.example.ui;

import java.util.HashMap;
import java.util.Map;

/*
    NotificationManager class is used to manage
    when notifications should be shown to the user
    This helps to avoid showing same warning again and again
 */
public class NotificationManager {

    // Stores the last spent value for each category
    private Map<String, Double> categoryNotificationState = new HashMap<>();

    // Flags to check if low balance notification already shown
    private boolean lowBalanceNotified = false;

    // Flag to check if total budget exceeded notificaton shown
    private boolean totalBudgetNotified = false;

    // This method checks if a category notification should be shown
    // It will notify only if the spent amount is higher than last time
    public boolean shouldNotifyCategory(String categoryName, double currentSpent) {
        Double lastSpent = categoryNotificationState.get(categoryName);
        if (lastSpent == null || currentSpent > lastSpent) {
            categoryNotificationState.put(categoryName, currentSpent);
            return true;
        }
        return false;
    }


    // This method checks if total budget notification should be shown
    // Notification is shown only once when budget is exceeded
    public boolean shouldNotifyTotalBudget(double currentSpent) {
        if (!totalBudgetNotified) {
            totalBudgetNotified = true;
            return true;
        }
        return false;
    }

    // This method checks if low balance warning should be shown
    // It avoids showing same low balance alert multiple times
    public boolean shouldNotifyLowBalance() {
        if (!lowBalanceNotified) {
            lowBalanceNotified = true;
            return true;
        }
        return false;
    }
}
