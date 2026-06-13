package com.scdlab.expensetracker.observer;

import com.scdlab.expensetracker.model.Expense;

public interface ExpenseObserver {

    void onExpenseAdded(Expense expense);

    void onExpenseDeleted(Expense expense);

    void onExpensesLoaded();
}
