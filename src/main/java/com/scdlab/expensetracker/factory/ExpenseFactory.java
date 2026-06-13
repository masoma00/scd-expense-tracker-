package com.scdlab.expensetracker.factory;

import com.scdlab.expensetracker.model.Expense;
import com.scdlab.expensetracker.model.ExpenseCategory;

import java.time.LocalDate;

public interface ExpenseFactory {

    Expense createExpense(String description, double amount, ExpenseCategory category, LocalDate date);

    String getProfileType();
}
