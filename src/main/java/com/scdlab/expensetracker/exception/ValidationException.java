package com.scdlab.expensetracker.exception;

public class ValidationException extends ExpenseTrackerException {

    public ValidationException(String message) {
        super(message);
    }

    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
