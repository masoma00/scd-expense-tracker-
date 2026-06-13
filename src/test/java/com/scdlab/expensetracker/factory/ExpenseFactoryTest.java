package com.scdlab.expensetracker.factory;

import com.scdlab.expensetracker.model.Expense;
import com.scdlab.expensetracker.model.ExpenseCategory;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExpenseFactoryTest {

    private final LocalDate date = LocalDate.of(2026, 6, 13);

    @Test
    void personalFactoryPrefixesFoodDescription() {
        PersonalExpenseFactory factory = new PersonalExpenseFactory();
        Expense expense = factory.createFoodExpense("Milk", 5.0, date);

        assertEquals("Personal", factory.getProfileType());
        assertTrue(expense.getDescription().startsWith("Groceries:"));
        assertEquals(ExpenseCategory.FOOD, expense.getCategory());
    }

    @Test
    void businessFactoryUsesBusinessProfile() {
        BusinessExpenseFactory factory = new BusinessExpenseFactory();
        Expense expense = factory.createTransportExpense("Taxi", 20.0, date);

        assertEquals("Business", expense.getProfileType());
        assertTrue(expense.getDescription().startsWith("Business Travel:"));
    }

    @Test
    void providerReturnsCorrectFactoryType() {
        ExpenseFactory personal = ExpenseFactoryProvider.getFactory("Personal");
        ExpenseFactory business = ExpenseFactoryProvider.getFactory("Business");

        assertEquals("Personal", personal.getProfileType());
        assertEquals("Business", business.getProfileType());
    }
}
