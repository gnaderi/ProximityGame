package com.gnaderi.proximitygame.ui;

import com.gnaderi.proximitygame.game.GameSnapshot;
import com.gnaderi.proximitygame.game.PlayerSnapshot;
import com.gnaderi.proximitygame.game.PlayerStatus;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

final class GameBoardPanel extends JPanel {
    private static final int PREFERRED_SIZE = 640;
    private static final int FIELD_MARGIN = 35;
    private static final int PLAYER_DIAMETER = 14;

    private GameSnapshot snapshot;

    GameBoardPanel() {
        setBackground(new Color(238, 242, 246));
        setPreferredSize(new Dimension(PREFERRED_SIZE, PREFERRED_SIZE));
    }

    void setSnapshot(GameSnapshot snapshot) {
        this.snapshot = snapshot;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        if (snapshot == null) {
            return;
        }

        Graphics2D graphics2D = (Graphics2D) graphics.create();
        try {
            graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int fieldWidth = Math.max(1, getWidth() - FIELD_MARGIN * 2);
            int fieldHeight = Math.max(1, getHeight() - FIELD_MARGIN * 2);
            drawField(graphics2D, fieldWidth, fieldHeight);

            for (PlayerSnapshot player : snapshot.getPlayers()) {
                if (player.getStatus() == PlayerStatus.ACTIVE) {
                    drawPlayer(graphics2D, player, fieldWidth, fieldHeight);
                }
            }
        } finally {
            graphics2D.dispose();
        }
    }

    private void drawField(Graphics2D graphics2D, int fieldWidth, int fieldHeight) {
        graphics2D.setColor(Color.WHITE);
        graphics2D.fillRect(FIELD_MARGIN, FIELD_MARGIN, fieldWidth, fieldHeight);

        graphics2D.setColor(new Color(218, 224, 230));
        for (int index = 1; index < 10; index++) {
            int x = FIELD_MARGIN + fieldWidth * index / 10;
            int y = FIELD_MARGIN + fieldHeight * index / 10;
            graphics2D.drawLine(x, FIELD_MARGIN, x, FIELD_MARGIN + fieldHeight);
            graphics2D.drawLine(FIELD_MARGIN, y, FIELD_MARGIN + fieldWidth, y);
        }

        graphics2D.setStroke(new BasicStroke(2f));
        graphics2D.setColor(new Color(60, 70, 80));
        graphics2D.drawRect(FIELD_MARGIN, FIELD_MARGIN, fieldWidth, fieldHeight);
        graphics2D.drawString(
                snapshot.getWidth() + "m x " + snapshot.getHeight() + "m",
                FIELD_MARGIN,
                FIELD_MARGIN - 10);
    }

    private void drawPlayer(Graphics2D graphics2D, PlayerSnapshot player, int fieldWidth, int fieldHeight) {
        int x = mapCoordinate(player.getXCoordinate(), snapshot.getWidth(), fieldWidth);
        int y = mapCoordinate(player.getYCoordinate(), snapshot.getHeight(), fieldHeight);
        Color playerColor = snapshot.getWinnerId() != null && snapshot.getWinnerId() == player.getId()
                ? new Color(35, 160, 80)
                : colorForPlayer(player.getId());

        int zoneWidth = zoneDiameter(snapshot.getPrivateZone(), snapshot.getWidth(), fieldWidth);
        int zoneHeight = zoneDiameter(snapshot.getPrivateZone(), snapshot.getHeight(), fieldHeight);
        graphics2D.setColor(new Color(
                playerColor.getRed(),
                playerColor.getGreen(),
                playerColor.getBlue(),
                35));
        graphics2D.fillOval(x - zoneWidth / 2, y - zoneHeight / 2, zoneWidth, zoneHeight);

        graphics2D.setColor(playerColor);
        graphics2D.fillOval(
                x - PLAYER_DIAMETER / 2,
                y - PLAYER_DIAMETER / 2,
                PLAYER_DIAMETER,
                PLAYER_DIAMETER);

        String label = Integer.toString(player.getId());
        FontMetrics metrics = graphics2D.getFontMetrics();
        graphics2D.setColor(new Color(30, 35, 40));
        graphics2D.drawString(
                label,
                x - metrics.stringWidth(label) / 2,
                y - PLAYER_DIAMETER / 2 - 3);
    }

    private int mapCoordinate(int coordinate, int fieldSize, int pixelSize) {
        if (fieldSize <= 1) {
            return FIELD_MARGIN + pixelSize / 2;
        }
        return FIELD_MARGIN + Math.round(coordinate * pixelSize / (float) (fieldSize - 1));
    }

    private int zoneDiameter(int radius, int fieldSize, int pixelSize) {
        if (fieldSize <= 1) {
            return pixelSize;
        }
        return Math.max(PLAYER_DIAMETER + 4, Math.round(radius * 2f * pixelSize / (fieldSize - 1)));
    }

    private Color colorForPlayer(int playerId) {
        float hue = (playerId * 0.137f) % 1f;
        return Color.getHSBColor(hue, 0.65f, 0.82f);
    }
}
