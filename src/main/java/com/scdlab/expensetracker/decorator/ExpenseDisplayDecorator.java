package com.scdlab.expensetracker.decorator;

public abstract class ExpenseDisplayDecorator implements ExpenseDisplay {

    protected final ExpenseDisplay wrapped;

    protected ExpenseDisplayDecorator(ExpenseDisplay wrapped) {
        this.wrapped = wrapped;
    }
}
