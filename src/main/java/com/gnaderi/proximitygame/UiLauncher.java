package com.gnaderi.proximitygame;

import com.gnaderi.proximitygame.ui.ProximityGameFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public final class UiLauncher {
    private UiLauncher() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            useSystemLookAndFeel();
            new ProximityGameFrame().setVisible(true);
        });
    }

    private static void useSystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Swing's cross-platform look and feel remains available.
        }
    }
}
