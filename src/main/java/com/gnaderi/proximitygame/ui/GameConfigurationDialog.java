package com.gnaderi.proximitygame.ui;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

final class GameConfigurationDialog {
    private GameConfigurationDialog() {
    }

    static GameConfiguration showDialog(Component parent, GameConfiguration current) {
        JSpinner widthSpinner = spinner(
                current.getWidth(),
                GameConfiguration.MIN_FIELD_SIZE,
                GameConfiguration.MAX_FIELD_SIZE,
                10);
        JSpinner heightSpinner = spinner(
                current.getHeight(),
                GameConfiguration.MIN_FIELD_SIZE,
                GameConfiguration.MAX_FIELD_SIZE,
                10);
        JSpinner playerSpinner = spinner(
                current.getPlayerCount(),
                GameConfiguration.MIN_PLAYERS,
                GameConfiguration.MAX_PLAYERS,
                1);
        JSpinner privateZoneSpinner = spinner(
                current.getPrivateZone(),
                1,
                GameConfiguration.MAX_PRIVATE_ZONE,
                1);

        JPanel panel = createPanel(widthSpinner, heightSpinner, playerSpinner, privateZoneSpinner);
        while (true) {
            int result = JOptionPane.showConfirmDialog(
                    parent,
                    panel,
                    "New Game Settings",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION) {
                return null;
            }

            try {
                return new GameConfiguration(
                        valueOf(widthSpinner),
                        valueOf(heightSpinner),
                        valueOf(playerSpinner),
                        valueOf(privateZoneSpinner));
            } catch (IllegalArgumentException exception) {
                JOptionPane.showMessageDialog(
                        parent,
                        exception.getMessage(),
                        "Invalid Settings",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static JPanel createPanel(
            JSpinner widthSpinner,
            JSpinner heightSpinner,
            JSpinner playerSpinner,
            JSpinner privateZoneSpinner) {
        JPanel panel = new JPanel(new GridBagLayout());
        addRow(panel, 0, "Field width (metres):", widthSpinner);
        addRow(panel, 1, "Field height (metres):", heightSpinner);
        addRow(panel, 2, "Players:", playerSpinner);
        addRow(panel, 3, "Proximity radius (metres):", privateZoneSpinner);
        return panel;
    }

    private static void addRow(JPanel panel, int row, String label, JSpinner spinner) {
        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridx = 0;
        labelConstraints.gridy = row;
        labelConstraints.anchor = GridBagConstraints.LINE_END;
        labelConstraints.insets = new Insets(5, 5, 5, 10);
        panel.add(new JLabel(label), labelConstraints);

        GridBagConstraints spinnerConstraints = new GridBagConstraints();
        spinnerConstraints.gridx = 1;
        spinnerConstraints.gridy = row;
        spinnerConstraints.anchor = GridBagConstraints.LINE_START;
        spinnerConstraints.insets = new Insets(5, 5, 5, 5);
        panel.add(spinner, spinnerConstraints);
    }

    private static JSpinner spinner(int value, int minimum, int maximum, int step) {
        return new JSpinner(new SpinnerNumberModel(value, minimum, maximum, step));
    }

    private static int valueOf(JSpinner spinner) {
        return ((Number) spinner.getValue()).intValue();
    }
}
