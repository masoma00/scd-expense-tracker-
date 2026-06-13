package com.scdlab.expensetracker.ui;

import com.scdlab.expensetracker.decorator.ExpenseDisplayFactory;
import com.scdlab.expensetracker.model.Expense;
import com.scdlab.expensetracker.observer.ExpenseObserver;
import com.scdlab.expensetracker.service.ExpenseService;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.util.List;

public class ExpenseTablePanel extends JPanel implements ExpenseObserver {

    private final ExpenseService expenseService;
    private final JLabel totalLabel = new JLabel("Total: 0.00");
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Description", "Amount", "Category", "Date", "Profile"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);

    public ExpenseTablePanel(ExpenseService expenseService) {
        this.expenseService = expenseService;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createTitledBorder("Expense List"));
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(totalLabel, BorderLayout.SOUTH);
    }

    public void loadExpenses() {
        tableModel.setRowCount(0);
        List<Expense> expenses = expenseService.getAllExpenses();
        for (Expense expense : expenses) {
            String displayDescription = ExpenseDisplayFactory.createDisplay(expense).getDisplayText();
            tableModel.addRow(new Object[]{
                    expense.getId(),
                    displayDescription,
                    String.format("%.2f", expense.getAmount()),
                    expense.getCategory().getLabel(),
                    expense.getDate(),
                    expense.getProfileType()
            });
        }
        totalLabel.setText(String.format("Total: %.2f", expenseService.calculateTotal(expenses)));
    }

    public Long getSelectedExpenseId() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }
        return (Long) tableModel.getValueAt(selectedRow, 0);
    }

    @Override
    public void onExpenseAdded(Expense expense) {
        loadExpenses();
    }

    @Override
    public void onExpenseDeleted(Expense expense) {
        loadExpenses();
    }

    @Override
    public void onExpensesLoaded() {
        // Table refresh is handled explicitly by loadExpenses().
    }
}
