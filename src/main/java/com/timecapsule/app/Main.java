package com.timecapsule.app;

import com.timecapsule.gui.LoginFrame;
import com.timecapsule.db.DatabaseInitializer;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        DatabaseInitializer.initialize();

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}