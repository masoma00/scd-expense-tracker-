package com.scdlab.expensetracker.decorator;

import com.scdlab.expensetracker.model.Expense;
import com.scdlab.expensetracker.model.ExpenseCategory;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ExpenseDecoratorTest {

    @Test
    void entertainmentExpenseIncludesTaxDecorator() {
        Expense expense = new Expense("Movie", 15.0, ExpenseCategory.ENTERTAINMENT, LocalDate.now(), "Personal");
        String display = ExpenseDisplayFactory.createDisplay(expense).getDisplayText();

        assertTrue(display.contains("tax"));
    }

    @Test
    void businessExpenseIncludesReimbursableNote() {
        Expense expense = new Expense("Supplies", 40.0, ExpenseCategory.OTHER, LocalDate.now(), "Business");
        String display = ExpenseDisplayFactory.createDisplay(expense).getDisplayText();

        assertTrue(display.contains("Reimbursable"));
    }
}
