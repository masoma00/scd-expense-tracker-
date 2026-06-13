package com.scdlab.expensetracker.observer;

import com.scdlab.expensetracker.model.Expense;

import java.util.ArrayList;
import java.util.List;

public class ExpenseSubject {

    private final List<ExpenseObserver> observers = new ArrayList<>();

    public void addObserver(ExpenseObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(ExpenseObserver observer) {
        observers.remove(observer);
    }

    public void notifyExpenseAdded(Expense expense) {
        for (ExpenseObserver observer : observers) {
            observer.onExpenseAdded(expense);
        }
    }

    public void notifyExpenseDeleted(Expense expense) {
        for (ExpenseObserver observer : observers) {
            observer.onExpenseDeleted(expense);
        }
    }

    public void notifyExpensesLoaded() {
        for (ExpenseObserver observer : observers) {
            observer.onExpensesLoaded();
        }
    }
}
