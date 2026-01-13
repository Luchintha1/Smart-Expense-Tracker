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

    public String getSymbol() {
        return symbol;
    }
}

