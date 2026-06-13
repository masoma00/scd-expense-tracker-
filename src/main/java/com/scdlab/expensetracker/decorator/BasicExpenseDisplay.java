package com.scdlab.expensetracker.decorator;

import com.scdlab.expensetracker.model.Expense;

public class BasicExpenseDisplay implements ExpenseDisplay {

    private final Expense expense;

    public BasicExpenseDisplay(Expense expense) {
        this.expense = expense;
    }

    public Expense getExpense() {
        return expense;
    }

    @Override
    public String getDisplayText() {
        return expense.getDescription();
    }
}
