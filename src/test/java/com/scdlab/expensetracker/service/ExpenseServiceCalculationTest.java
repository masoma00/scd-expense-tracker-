package com.scdlab.expensetracker.service;

import com.scdlab.expensetracker.model.Expense;
import com.scdlab.expensetracker.model.ExpenseCategory;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExpenseServiceCalculationTest {

    @Test
    void calculateTotalSumsAllAmounts() {
        ExpenseService service = new ExpenseService(null, null, null);
        List<Expense> expenses = List.of(
                new Expense("A", 10.0, ExpenseCategory.FOOD, LocalDate.now(), "Personal"),
                new Expense("B", 20.5, ExpenseCategory.TRANSPORT, LocalDate.now(), "Personal")
        );

        assertEquals(30.5, service.calculateTotal(expenses));
    }
}
