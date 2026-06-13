package com.scdlab.expensetracker.model;

public enum ExpenseCategory {
    FOOD("Food"),
    TRANSPORT("Transport"),
    ENTERTAINMENT("Entertainment"),
    UTILITIES("Utilities"),
    OTHER("Other");

    private final String label;

    ExpenseCategory(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static ExpenseCategory fromLabel(String label) {
        for (ExpenseCategory category : values()) {
            if (category.label.equalsIgnoreCase(label) || category.name().equalsIgnoreCase(label)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Unknown category: " + label);
    }
}
