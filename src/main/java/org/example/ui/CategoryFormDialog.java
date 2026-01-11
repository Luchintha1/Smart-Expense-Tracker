package org.example.ui;

import javax.swing.*;
import java.awt.*;

public class CategoryFormDialog extends JDialog {

    public CategoryFormDialog() {
        setTitle("Add Category");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setModal(true);

        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Category Name:"));
        add(new JTextField());

        add(new JLabel("Allocated Budget:"));
        add(new JTextField());

        JButton save = new JButton("Save");
        add(new JLabel());
        add(save);
    }
}
