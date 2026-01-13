package org.example.ui;

import javax.swing.*;
import java.awt.*;

public class ChartsPanel extends JPanel {

    public ChartsPanel() {
        setLayout(new GridLayout(2, 1, 10, 10));

        add(createProgress("Total Budget Used", 65));
        add(createProgress("Remaining Balance", 35));
    }

    private JPanel createProgress(String title, int value) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));

        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(value);
        bar.setStringPainted(true);

        if (value > 80) {
            bar.setForeground(Color.RED);
        } else {
            bar.setForeground(new Color(60, 160, 80));
        }

        panel.add(bar, BorderLayout.CENTER);
        return panel;
    }
}
