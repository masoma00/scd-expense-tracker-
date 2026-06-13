package com.scdlab.expensetracker.decorator;

public class NoteDecorator extends ExpenseDisplayDecorator {

    private final String note;

    public NoteDecorator(ExpenseDisplay wrapped, String note) {
        super(wrapped);
        this.note = note;
    }

    @Override
    public String getDisplayText() {
        return wrapped.getDisplayText() + " [" + note + "]";
    }
}
