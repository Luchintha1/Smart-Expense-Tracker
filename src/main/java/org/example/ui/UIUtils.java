package org.example.ui;

import javax.swing.*;
import java.awt.*;

/*
    UIUtils class contains common UI related
    helper methods such as fonts and colors
 */
public class UIUtils {

    // Font used for titles in the UI
    public static Font titleFont() {
        return new Font("Segoe UI", Font.BOLD, 16);
    }

    // Primary color used across the application
    public static Color primaryColor() {
        return new Color(45, 125, 210);
    }
}
