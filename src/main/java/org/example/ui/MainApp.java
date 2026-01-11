package org.example.ui;

import javax.swing.SwingUtilities;

// The main entry to the application
public class MainApp {
    public static void main(String[] args) {

        // This asynchronous function calls the MainFrame method which creates the main UI Panel
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });

    }
}
