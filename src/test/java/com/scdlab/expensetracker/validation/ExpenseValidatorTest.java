package com.scdlab.expensetracker.validation;

import com.scdlab.expensetracker.exception.ValidationException;
import com.scdlab.expensetracker.model.ExpenseCategory;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ExpenseValidatorTest {

    @Test
    void validateAmountAcceptsPositiveNumber() {
        assertEquals(25.5, ExpenseValidator.validateAmount("25.5"));
    }

    @Test
    void validateAmountRejectsZero() {
        assertThrows(ValidationException.class, () -> ExpenseValidator.validateAmount("0"));
    }

    @Test
    void validateAmountRejectsInvalidText() {
        assertThrows(ValidationException.class, () -> ExpenseValidator.validateAmount("abc"));
    }

    @Test
    void validateDescriptionRejectsEmptyValue() {
        assertThrows(ValidationException.class, () -> ExpenseValidator.validateDescription("  "));
    }

    @Test
    void validateCategoryReturnsMatchingEnum() {
        assertEquals(ExpenseCategory.FOOD, ExpenseValidator.validateCategory("Food"));
    }

    @Test
    void validateDateParsesIsoFormat() {
        assertEquals(LocalDate.of(2026, 6, 13), ExpenseValidator.validateDate("2026-06-13"));
    }
}
