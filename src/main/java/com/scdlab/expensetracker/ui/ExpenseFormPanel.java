package com.scdlab.expensetracker.ui;

import com.scdlab.expensetracker.exception.ExpenseTrackerException;
import com.scdlab.expensetracker.exception.ValidationException;
import com.scdlab.expensetracker.model.ExpenseCategory;
import com.scdlab.expensetracker.service.ExpenseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;

public class ExpenseFormPanel extends JPanel {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExpenseFormPanel.class);

    private final ExpenseService expenseService;
    private final Runnable refreshCallback;

    private final JTextField descriptionField = new JTextField(20);
    private final JTextField amountField = new JTextField(10);
    private final JTextField dateField = new JTextField(LocalDate.now().toString(), 10);
    private final JComboBox<ExpenseCategory> categoryBox = new JComboBox<>(ExpenseCategory.values());
    private final JComboBox<String> profileBox = new JComboBox<>(new String[]{"Personal", "Business"});

    public ExpenseFormPanel(ExpenseService expenseService, Runnable refreshCallback) {
        this.expenseService = expenseService;
        this.refreshCallback = refreshCallback;
        buildLayout();
    }

    private void buildLayout() {
        setBorder(BorderFactory.createTitledBorder("Add Expense"));
        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(4, 4, 4, 4);
        constraints.fill = GridBagConstraints.HORIZONTAL;

        addField(constraints, 0, "Description", descriptionField);
        addField(constraints, 1, "Amount", amountField);
        addField(constraints, 2, "Date (yyyy-MM-dd)", dateField);
        addField(constraints, 3, "Category", categoryBox);
        addField(constraints, 4, "Profile", profileBox);

        JButton addButton = new JButton("Add Expense");
        addButton.addActionListener(event -> handleAddExpense());
        constraints.gridx = 1;
        constraints.gridy = 5;
        add(addButton, constraints);
    }

    private void addField(GridBagConstraints constraints, int row, String label, java.awt.Component field) {
        constraints.gridx = 0;
        constraints.gridy = row;
        add(new JLabel(label), constraints);
        constraints.gridx = 1;
        add(field, constraints);
    }

    private void handleAddExpense() {
        try {
            expenseService.addExpense(
                    descriptionField.getText(),
                    amountField.getText(),
                    ((ExpenseCategory) categoryBox.getSelectedItem()).getLabel(),
                    dateField.getText(),
                    (String) profileBox.getSelectedItem()
            );
            clearForm();
            refreshCallback.run();
            JOptionPane.showMessageDialog(this, "Expense added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (ValidationException exception) {
            LOGGER.warn("Validation failed: {}", exception.getMessage());
            JOptionPane.showMessageDialog(this, exception.getMessage(), "Invalid Input", JOptionPane.WARNING_MESSAGE);
        } catch (ExpenseTrackerException exception) {
            LOGGER.error("Failed to add expense.", exception);
            JOptionPane.showMessageDialog(this, exception.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception exception) {
            LOGGER.error("Unexpected error while adding expense.", exception);
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        descriptionField.setText("");
        amountField.setText("");
        dateField.setText(LocalDate.now().toString());
    }
}
