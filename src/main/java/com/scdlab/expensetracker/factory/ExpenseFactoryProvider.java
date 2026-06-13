package com.scdlab.expensetracker.factory;

public final class ExpenseFactoryProvider {

    private ExpenseFactoryProvider() {
    }

    public static ExpenseFactory getFactory(String profileType) {
        if ("Business".equalsIgnoreCase(profileType)) {
            return new BusinessExpenseFactory();
        }
        return new PersonalExpenseFactory();
    }

    public static AbstractExpenseFactory getAbstractFactory(String profileType) {
        if ("Business".equalsIgnoreCase(profileType)) {
            return new BusinessExpenseFactory();
        }
        return new PersonalExpenseFactory();
    }
}
