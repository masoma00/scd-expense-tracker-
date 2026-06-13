package com.scdlab.expensetracker.decorator;

public class TaxDecorator extends ExpenseDisplayDecorator {

    private final double taxRate;

    public TaxDecorator(ExpenseDisplay wrapped, double taxRate) {
        super(wrapped);
        this.taxRate = taxRate;
    }

    @Override
    public String getDisplayText() {
        return wrapped.getDisplayText() + String.format(" (+ %.0f%% tax)", taxRate * 100);
    }
}
