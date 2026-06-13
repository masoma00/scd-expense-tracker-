package com.scdlab.expensetracker;

import com.scdlab.expensetracker.ui.MainFrame;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public final class App {

    private static final Logger LOGGER = LoggerFactory.getLogger(App.class);

    private App() {
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception exception) {
            LOGGER.warn("Could not set system look and feel.", exception);
        }

        SwingUtilities.invokeLater(() -> {
            LOGGER.info("Starting SCD Expense Tracker.");
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
