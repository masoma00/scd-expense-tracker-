package com.scdlab.expensetracker.factory;

import com.scdlab.expensetracker.model.Expense;
import com.scdlab.expensetracker.model.ExpenseCategory;

import java.time.LocalDate;

public class PersonalExpenseFactory extends AbstractExpenseFactory implements ExpenseFactory {

    @Override
    public Expense createFoodExpense(String description, double amount, LocalDate date) {
        return buildExpense("Groceries: " + description, amount, ExpenseCategory.FOOD, date);
    }

    @Override
    public Expense createTransportExpense(String description, double amount, LocalDate date) {
        return buildExpense("Commute: " + description, amount, ExpenseCategory.TRANSPORT, date);
    }

    @Override
    public Expense createOtherExpense(String description, double amount, LocalDate date) {
        return buildExpense(description, amount, ExpenseCategory.OTHER, date);
    }

    @Override
    public Expense createExpense(String description, double amount, ExpenseCategory category, LocalDate date) {
        return createExpense(category, description, amount, date);
    }

    @Override
    public String getProfileType() {
        return "Personal";
    }

    private Expense buildExpense(String description, double amount, ExpenseCategory category, LocalDate date) {
        Expense expense = new Expense(description, amount, category, date, getProfileType());
        return expense;
    }
}
