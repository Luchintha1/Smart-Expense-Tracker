package org.example.model;

// The three available currencies and related symbols
public enum Currency {
    LKR("Rs"),
    USD("$"),
    AUD("A$");

    private final String symbol;

    Currency(String symbol) {
        this.symbol = symbol;
    }

    // Use to select the correct currency symbol through available Currencies
    public String getSymbol() {
        return symbol;
    }
}

