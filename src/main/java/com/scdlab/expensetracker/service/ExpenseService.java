package com.scdlab.expensetracker.service;

import com.scdlab.expensetracker.db.ExpenseRepository;
import com.scdlab.expensetracker.factory.AbstractExpenseFactory;
import com.scdlab.expensetracker.factory.ExpenseFactoryProvider;
import com.scdlab.expensetracker.io.ExpenseFileService;
import com.scdlab.expensetracker.model.Expense;
import com.scdlab.expensetracker.model.ExpenseCategory;
import com.scdlab.expensetracker.observer.ExpenseSubject;
import com.scdlab.expensetracker.validation.ExpenseValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

public class ExpenseService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExpenseService.class);

    private final ExpenseRepository repository;
    private final ExpenseFileService fileService;
    private final ExpenseSubject subject;

    public ExpenseService(ExpenseRepository repository, ExpenseFileService fileService, ExpenseSubject subject) {
        this.repository = repository;
        this.fileService = fileService;
        this.subject = subject;
    }

    public Expense addExpense(String description, String amountText, String categoryText,
                              String dateText, String profileType) {
        ExpenseValidator.validateDescription(description);
        double amount = ExpenseValidator.validateAmount(amountText);
        ExpenseCategory category = ExpenseValidator.validateCategory(categoryText);
        LocalDate date = ExpenseValidator.validateDate(dateText);

        AbstractExpenseFactory factory = ExpenseFactoryProvider.getAbstractFactory(profileType);
        Expense expense = factory.createExpense(category, description.trim(), amount, date);
        Expense saved = repository.save(expense);
        subject.notifyExpenseAdded(saved);
        LOGGER.info("Added expense id={} amount={}", saved.getId(), saved.getAmount());
        return saved;
    }

    public List<Expense> getAllExpenses() {
        List<Expense> expenses = repository.findAll();
        subject.notifyExpensesLoaded();
        return expenses;
    }

    public void deleteExpense(long id) {
        Expense expense = repository.findById(id)
                .orElseThrow(() -> new com.scdlab.expensetracker.exception.ExpenseTrackerException("Expense not found."));
        repository.deleteById(id);
        subject.notifyExpenseDeleted(expense);
        LOGGER.info("Deleted expense id={}", id);
    }

    public double calculateTotal(List<Expense> expenses) {
        return expenses.stream().mapToDouble(Expense::getAmount).sum();
    }

    public void exportExpenses(Path path) {
        fileService.exportToCsv(path, repository.findAll());
    }

    public void importExpenses(Path path) {
        List<Expense> imported = fileService.importFromCsv(path);
        for (Expense expense : imported) {
            Expense saved = repository.save(expense);
            subject.notifyExpenseAdded(saved);
        }
    }
}
