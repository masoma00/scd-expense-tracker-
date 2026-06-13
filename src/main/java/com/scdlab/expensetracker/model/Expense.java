package com.scdlab.expensetracker.model;

import java.time.LocalDate;
import java.util.Objects;

public class Expense {

    private Long id;
    private String description;
    private double amount;
    private ExpenseCategory category;
    private LocalDate date;
    private String profileType;

    public Expense() {
        this.date = LocalDate.now();
    }

    public Expense(String description, double amount, ExpenseCategory category, LocalDate date, String profileType) {
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date == null ? LocalDate.now() : date;
        this.profileType = profileType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public ExpenseCategory getCategory() {
        return category;
    }

    public void setCategory(ExpenseCategory category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getProfileType() {
        return profileType;
    }

    public void setProfileType(String profileType) {
        this.profileType = profileType;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Expense expense = (Expense) object;
        return Objects.equals(id, expense.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
