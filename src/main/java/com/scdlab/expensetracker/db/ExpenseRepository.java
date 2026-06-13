package com.scdlab.expensetracker.db;

import com.scdlab.expensetracker.exception.ExpenseTrackerException;
import com.scdlab.expensetracker.model.Expense;
import com.scdlab.expensetracker.model.ExpenseCategory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExpenseRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExpenseRepository.class);

    public Expense save(Expense expense) {
        String sql = """
                INSERT INTO expenses (description, amount, category, expense_date, profile_type)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement statement = getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, expense.getDescription());
            statement.setDouble(2, expense.getAmount());
            statement.setString(3, expense.getCategory().name());
            statement.setString(4, expense.getDate().toString());
            statement.setString(5, expense.getProfileType());
            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    expense.setId(keys.getLong(1));
                }
            }
            return expense;
        } catch (SQLException exception) {
            LOGGER.error("Failed to save expense.", exception);
            throw new ExpenseTrackerException("Could not save expense to database.", exception);
        }
    }

    public List<Expense> findAll() {
        String sql = "SELECT id, description, amount, category, expense_date, profile_type FROM expenses ORDER BY expense_date DESC";
        List<Expense> expenses = new ArrayList<>();

        try (PreparedStatement statement = getConnection().prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                expenses.add(mapRow(resultSet));
            }
            return expenses;
        } catch (SQLException exception) {
            LOGGER.error("Failed to load expenses.", exception);
            throw new ExpenseTrackerException("Could not load expenses from database.", exception);
        }
    }

    public void deleteById(long id) {
        String sql = "DELETE FROM expenses WHERE id = ?";
        try (PreparedStatement statement = getConnection().prepareStatement(sql)) {
            statement.setLong(1, id);
            int deleted = statement.executeUpdate();
            if (deleted == 0) {
                throw new ExpenseTrackerException("Expense not found for deletion.");
            }
        } catch (SQLException exception) {
            LOGGER.error("Failed to delete expense with id {}", id, exception);
            throw new ExpenseTrackerException("Could not delete expense from database.", exception);
        }
    }

    public Optional<Expense> findById(long id) {
        String sql = "SELECT id, description, amount, category, expense_date, profile_type FROM expenses WHERE id = ?";
        try (PreparedStatement statement = getConnection().prepareStatement(sql)) {
            statement.setLong(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapRow(resultSet));
                }
                return Optional.empty();
            }
        } catch (SQLException exception) {
            LOGGER.error("Failed to find expense with id {}", id, exception);
            throw new ExpenseTrackerException("Could not find expense in database.", exception);
        }
    }

    private Expense mapRow(ResultSet resultSet) throws SQLException {
        Expense expense = new Expense();
        expense.setId(resultSet.getLong("id"));
        expense.setDescription(resultSet.getString("description"));
        expense.setAmount(resultSet.getDouble("amount"));
        expense.setCategory(ExpenseCategory.valueOf(resultSet.getString("category")));
        expense.setDate(LocalDate.parse(resultSet.getString("expense_date")));
        expense.setProfileType(resultSet.getString("profile_type"));
        return expense;
    }

    private Connection getConnection() {
        return DatabaseManager.getInstance().getConnection();
    }
}
