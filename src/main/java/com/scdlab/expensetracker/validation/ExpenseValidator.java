package com.scdlab.expensetracker.validation;

import com.scdlab.expensetracker.exception.ValidationException;
import com.scdlab.expensetracker.model.ExpenseCategory;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public final class ExpenseValidator {

    private ExpenseValidator() {
    }

    public static void validateDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new ValidationException("Description cannot be empty.");
        }
        if (description.trim().length() > 100) {
            throw new ValidationException("Description must be 100 characters or fewer.");
        }
    }

    public static double validateAmount(String amountText) {
        if (amountText == null || amountText.trim().isEmpty()) {
            throw new ValidationException("Amount is required.");
        }
        try {
            double amount = Double.parseDouble(amountText.trim());
            if (amount <= 0) {
                throw new ValidationException("Amount must be greater than zero.");
            }
            if (amount > 1_000_000) {
                throw new ValidationException("Amount exceeds the allowed limit.");
            }
            return amount;
        } catch (NumberFormatException exception) {
            throw new ValidationException("Amount must be a valid number.", exception);
        }
    }

    public static ExpenseCategory validateCategory(String categoryText) {
        if (categoryText == null || categoryText.trim().isEmpty()) {
            throw new ValidationException("Category is required.");
        }
        try {
            return ExpenseCategory.fromLabel(categoryText.trim());
        } catch (IllegalArgumentException exception) {
            throw new ValidationException("Please select a valid category.", exception);
        }
    }

    public static LocalDate validateDate(String dateText) {
        if (dateText == null || dateText.trim().isEmpty()) {
            throw new ValidationException("Date is required.");
        }
        try {
            return LocalDate.parse(dateText.trim());
        } catch (DateTimeParseException exception) {
            throw new ValidationException("Date must be in yyyy-MM-dd format.", exception);
        }
    }
}
