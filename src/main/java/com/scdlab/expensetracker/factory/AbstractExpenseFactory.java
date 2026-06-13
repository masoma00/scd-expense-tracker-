package com.scdlab.expensetracker.factory;

import com.scdlab.expensetracker.model.Expense;
import com.scdlab.expensetracker.model.ExpenseCategory;

import java.time.LocalDate;

public abstract class AbstractExpenseFactory {

    public abstract Expense createFoodExpense(String description, double amount, LocalDate date);

    public abstract Expense createTransportExpense(String description, double amount, LocalDate date);

    public abstract Expense createOtherExpense(String description, double amount, LocalDate date);

    public Expense createExpense(ExpenseCategory category, String description, double amount, LocalDate date) {
        return switch (category) {
            case FOOD -> createFoodExpense(description, amount, date);
            case TRANSPORT -> createTransportExpense(description, amount, date);
            default -> createOtherExpense(description, amount, date);
        };
    }
}
