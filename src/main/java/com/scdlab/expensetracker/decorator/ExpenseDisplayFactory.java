package com.scdlab.expensetracker.decorator;

import com.scdlab.expensetracker.model.Expense;
import com.scdlab.expensetracker.model.ExpenseCategory;

public final class ExpenseDisplayFactory {

    private ExpenseDisplayFactory() {
    }

    public static ExpenseDisplay createDisplay(Expense expense) {
        ExpenseDisplay display = new BasicExpenseDisplay(expense);
        if (expense.getCategory() == ExpenseCategory.ENTERTAINMENT) {
            display = new TaxDecorator(display, 0.10);
        }
        if ("Business".equalsIgnoreCase(expense.getProfileType())) {
            display = new NoteDecorator(display, "Reimbursable");
        }
        return display;
    }
}
