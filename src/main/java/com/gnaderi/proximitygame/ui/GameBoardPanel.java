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
    static final int PIXELS_PER_METRE = 6;

    private static final int FIELD_MARGIN = 35;
    private static final int PLAYER_DIAMETER = 14;

    private GameSnapshot snapshot;

    GameBoardPanel() {
        setBackground(new Color(238, 242, 246));
        setPreferredSize(new Dimension(670, 670));
    }

    void setSnapshot(GameSnapshot snapshot) {
        this.snapshot = snapshot;
        FieldGeometry geometry = geometry();
        setPreferredSize(new Dimension(geometry.getPreferredWidth(), geometry.getPreferredHeight()));
        revalidate();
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
            graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
            FieldGeometry geometry = geometry();
            drawField(graphics2D, geometry);
            graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            for (PlayerSnapshot player : snapshot.getPlayers()) {
                if (player.getStatus() == PlayerStatus.ACTIVE) {
                    drawPlayerZone(graphics2D, player, geometry);
                }
            }
            for (PlayerSnapshot player : snapshot.getPlayers()) {
                if (player.getStatus() == PlayerStatus.ACTIVE) {
                    drawPlayer(graphics2D, player, geometry);
                }
            }
        } finally {
            graphics2D.dispose();
        }
    }

    private void drawField(Graphics2D graphics2D, FieldGeometry geometry) {
        int left = geometry.getLeft();
        int top = geometry.getTop();
        int fieldWidth = geometry.getPixelWidth();
        int fieldHeight = geometry.getPixelHeight();

        graphics2D.setColor(Color.WHITE);
        graphics2D.fillRect(left, top, fieldWidth, fieldHeight);

        for (int metre = 0; metre <= geometry.getFieldWidthMetres(); metre++) {
            boolean tenMetreLine = metre % 10 == 0;
            graphics2D.setColor(tenMetreLine ? new Color(175, 185, 195) : new Color(225, 230, 235));
            int x = geometry.gridLineX(metre);
            graphics2D.drawLine(x, top, x, top + fieldHeight);
        }
        for (int metre = 0; metre <= geometry.getFieldHeightMetres(); metre++) {
            boolean tenMetreLine = metre % 10 == 0;
            graphics2D.setColor(tenMetreLine ? new Color(175, 185, 195) : new Color(225, 230, 235));
            int y = geometry.gridLineY(metre);
            graphics2D.drawLine(left, y, left + fieldWidth, y);
        }

        graphics2D.setStroke(new BasicStroke(2f));
        graphics2D.setColor(new Color(60, 70, 80));
        graphics2D.drawRect(left, top, fieldWidth, fieldHeight);
        graphics2D.drawString(
                snapshot.getWidth() + "m x " + snapshot.getHeight() + "m - each cell is 1m x 1m",
                left,
                top - 10);
    }

    private void drawPlayerZone(Graphics2D graphics2D, PlayerSnapshot player, FieldGeometry geometry) {
        int x = geometry.toPixelX(player.getXCoordinate());
        int y = geometry.toPixelY(player.getYCoordinate());
        Color playerColor = colorForPlayer(player.getId());
        int zoneDiameter = geometry.metresToPixels(snapshot.getPrivateZone() * 2d);
        graphics2D.setColor(new Color(
                playerColor.getRed(),
                playerColor.getGreen(),
                playerColor.getBlue(),
                35));
        graphics2D.fillOval(
                x - zoneDiameter / 2,
                y - zoneDiameter / 2,
                zoneDiameter,
                zoneDiameter);
    }

    private void drawPlayer(Graphics2D graphics2D, PlayerSnapshot player, FieldGeometry geometry) {
        int x = geometry.toPixelX(player.getXCoordinate());
        int y = geometry.toPixelY(player.getYCoordinate());
        Color playerColor = snapshot.getWinnerId() != null && snapshot.getWinnerId() == player.getId()
                ? new Color(35, 160, 80)
                : colorForPlayer(player.getId());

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
                y - PLAYER_DIAMETER / 2 - 5);
    }

    private FieldGeometry geometry() {
        return FieldGeometry.oneMetreGrid(
                snapshot.getWidth(),
                snapshot.getHeight(),
                PIXELS_PER_METRE,
                FIELD_MARGIN);
    }

    private Color colorForPlayer(int playerId) {
        float hue = (playerId * 0.137f) % 1f;
        return Color.getHSBColor(hue, 0.65f, 0.82f);
    }
}
