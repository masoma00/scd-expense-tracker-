package com.scdlab.expensetracker.ui;

import com.scdlab.expensetracker.db.ExpenseRepository;
import com.scdlab.expensetracker.exception.ExpenseTrackerException;
import com.scdlab.expensetracker.io.ExpenseFileService;
import com.scdlab.expensetracker.observer.ExpenseSubject;
import com.scdlab.expensetracker.service.ExpenseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;
import java.nio.file.Path;

public class MainFrame extends JFrame {

    private static final Logger LOGGER = LoggerFactory.getLogger(MainFrame.class);

    private final ExpenseService expenseService;
    private final ExpenseSubject subject;
    private final ExpenseTablePanel tablePanel;

    public MainFrame() {
        super("SCD Expense Tracker");
        ExpenseRepository repository = new ExpenseRepository();
        ExpenseFileService fileService = new ExpenseFileService();
        subject = new ExpenseSubject();
        expenseService = new ExpenseService(repository, fileService, subject);
        tablePanel = new ExpenseTablePanel(expenseService);
        subject.addObserver(tablePanel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setJMenuBar(createMenuBar());
        setLayout(new BorderLayout(10, 10));
        add(new ExpenseFormPanel(expenseService, tablePanel::loadExpenses), BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
        tablePanel.loadExpenses();
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem exportItem = new JMenuItem("Export CSV...");
        exportItem.addActionListener(event -> handleExport());
        fileMenu.add(exportItem);

        JMenuItem importItem = new JMenuItem("Import CSV...");
        importItem.addActionListener(event -> handleImport());
        fileMenu.add(importItem);

        fileMenu.addSeparator();

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(event -> dispose());
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        return menuBar;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(event -> tablePanel.loadExpenses());

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.addActionListener(event -> handleDelete());

        panel.add(refreshButton);
        panel.add(deleteButton);
        return panel;
    }

    private void handleDelete() {
        Long selectedId = tablePanel.getSelectedExpenseId();
        if (selectedId == null) {
            JOptionPane.showMessageDialog(this, "Select an expense to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this, "Delete selected expense?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            expenseService.deleteExpense(selectedId);
            tablePanel.loadExpenses();
        } catch (ExpenseTrackerException exception) {
            LOGGER.error("Delete failed.", exception);
            JOptionPane.showMessageDialog(this, exception.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception exception) {
            LOGGER.error("Unexpected delete error.", exception);
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleExport() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("expenses.csv"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {
            Path path = chooser.getSelectedFile().toPath();
            expenseService.exportExpenses(path);
            JOptionPane.showMessageDialog(this, "Expenses exported successfully.", "Export", JOptionPane.INFORMATION_MESSAGE);
        } catch (ExpenseTrackerException exception) {
            LOGGER.error("Export failed.", exception);
            JOptionPane.showMessageDialog(this, exception.getMessage(), "Export Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleImport() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {
            Path path = chooser.getSelectedFile().toPath();
            expenseService.importExpenses(path);
            tablePanel.loadExpenses();
            JOptionPane.showMessageDialog(this, "Expenses imported successfully.", "Import", JOptionPane.INFORMATION_MESSAGE);
        } catch (ExpenseTrackerException exception) {
            LOGGER.error("Import failed.", exception);
            JOptionPane.showMessageDialog(this, exception.getMessage(), "Import Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
