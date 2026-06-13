package com.scdlab.expensetracker.db;

import com.scdlab.expensetracker.exception.ExpenseTrackerException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class DatabaseManager {

    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseManager.class);
    private static DatabaseManager instance;

    private final Connection connection;

    private DatabaseManager() {
        try {
            connection = DriverManager.getConnection("jdbc:sqlite:expenses.db");
            initializeSchema();
            LOGGER.info("Database connection established.");
        } catch (SQLException exception) {
            LOGGER.error("Failed to connect to database.", exception);
            throw new ExpenseTrackerException("Unable to connect to the database.", exception);
        }
    }

    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public Connection getConnection() {
        try {
            if (connection.isClosed()) {
                throw new ExpenseTrackerException("Database connection is closed.");
            }
        } catch (SQLException exception) {
            throw new ExpenseTrackerException("Database connection check failed.", exception);
        }
        return connection;
    }

    private void initializeSchema() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS expenses (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    description TEXT NOT NULL,
                    amount REAL NOT NULL,
                    category TEXT NOT NULL,
                    expense_date TEXT NOT NULL,
                    profile_type TEXT NOT NULL
                )
                """;
        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }
}
