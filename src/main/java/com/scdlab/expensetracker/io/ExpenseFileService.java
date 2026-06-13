package com.scdlab.expensetracker.io;

import com.scdlab.expensetracker.exception.ExpenseTrackerException;
import com.scdlab.expensetracker.model.Expense;
import com.scdlab.expensetracker.model.ExpenseCategory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseFileService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExpenseFileService.class);
    private static final String CSV_HEADER = "description,amount,category,date,profileType";

    public void exportToCsv(Path filePath, List<Expense> expenses) {
        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            writer.write(CSV_HEADER);
            writer.newLine();
            for (Expense expense : expenses) {
                writer.write(String.join(",",
                        escape(expense.getDescription()),
                        String.valueOf(expense.getAmount()),
                        expense.getCategory().name(),
                        expense.getDate().toString(),
                        expense.getProfileType()));
                writer.newLine();
            }
            LOGGER.info("Exported {} expenses to {}", expenses.size(), filePath);
        } catch (IOException exception) {
            LOGGER.error("Failed to export expenses to {}", filePath, exception);
            throw new ExpenseTrackerException("Could not export expenses to file.", exception);
        }
    }

    public List<Expense> importFromCsv(Path filePath) {
        if (!Files.exists(filePath)) {
            throw new ExpenseTrackerException("Import file does not exist: " + filePath);
        }

        List<Expense> expenses = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line = reader.readLine();
            if (line == null || !line.equalsIgnoreCase(CSV_HEADER)) {
                throw new ExpenseTrackerException("Invalid CSV format. Expected header: " + CSV_HEADER);
            }

            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                expenses.add(parseLine(line));
            }
            LOGGER.info("Imported {} expenses from {}", expenses.size(), filePath);
            return expenses;
        } catch (IOException exception) {
            LOGGER.error("Failed to import expenses from {}", filePath, exception);
            throw new ExpenseTrackerException("Could not import expenses from file.", exception);
        }
    }

    private Expense parseLine(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length != 5) {
            throw new ExpenseTrackerException("Invalid CSV row: " + line);
        }
        try {
            Expense expense = new Expense();
            expense.setDescription(unescape(parts[0]));
            expense.setAmount(Double.parseDouble(parts[1]));
            expense.setCategory(ExpenseCategory.valueOf(parts[2]));
            expense.setDate(LocalDate.parse(parts[3]));
            expense.setProfileType(parts[4]);
            return expense;
        } catch (RuntimeException exception) {
            throw new ExpenseTrackerException("Invalid data in CSV row: " + line, exception);
        }
    }

    private String escape(String value) {
        return value.replace(",", ";");
    }

    private String unescape(String value) {
        return value.replace(";", ",");
    }
}
