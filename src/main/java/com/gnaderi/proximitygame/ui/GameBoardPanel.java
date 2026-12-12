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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Locale;
import java.util.function.IntConsumer;

final class GameBoardPanel extends JPanel {
    private static final int PREFERRED_SIZE = 640;
    private static final int FIELD_MARGIN = 35;
    private static final int PLAYER_DIAMETER = 14;
    private static final int CLICK_RADIUS = 12;

    private GameSnapshot snapshot;
    private Integer selectedPlayerId;
    private IntConsumer playerSelectionListener;

    GameBoardPanel() {
        setBackground(new Color(238, 242, 246));
        setPreferredSize(new Dimension(PREFERRED_SIZE, PREFERRED_SIZE));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                selectPlayerAt(event.getX(), event.getY());
            }
        });
    }

    void setSnapshot(GameSnapshot snapshot) {
        this.snapshot = snapshot;
        repaint();
    }

    void setSelectedPlayerId(Integer selectedPlayerId) {
        this.selectedPlayerId = selectedPlayerId;
        repaint();
    }

    void setPlayerSelectionListener(IntConsumer playerSelectionListener) {
        this.playerSelectionListener = playerSelectionListener;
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
            FieldGeometry geometry = geometry();
            drawField(graphics2D, geometry);

            for (PlayerSnapshot player : snapshot.getPlayers()) {
                if (player.getStatus() == PlayerStatus.ACTIVE) {
                    drawPlayerZone(graphics2D, player, geometry);
                }
            }

            drawSelectedPlayerDistances(graphics2D, geometry);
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

        graphics2D.setColor(new Color(218, 224, 230));
        for (int index = 1; index < 10; index++) {
            int x = left + fieldWidth * index / 10;
            int y = top + fieldHeight * index / 10;
            graphics2D.drawLine(x, top, x, top + fieldHeight);
            graphics2D.drawLine(left, y, left + fieldWidth, y);
        }

        graphics2D.setStroke(new BasicStroke(2f));
        graphics2D.setColor(new Color(60, 70, 80));
        graphics2D.drawRect(left, top, fieldWidth, fieldHeight);
        graphics2D.drawString(
                snapshot.getWidth() + "m x " + snapshot.getHeight() + "m",
                left,
                top - 10);
    }

    private void drawSelectedPlayerDistances(Graphics2D graphics2D, FieldGeometry geometry) {
        PlayerSnapshot selectedPlayer = findPlayer(selectedPlayerId);
        if (selectedPlayer == null || selectedPlayer.getStatus() != PlayerStatus.ACTIVE) {
            return;
        }

        int selectedX = geometry.toPixelX(selectedPlayer.getXCoordinate());
        int selectedY = geometry.toPixelY(selectedPlayer.getYCoordinate());
        for (PlayerSnapshot otherPlayer : snapshot.getPlayers()) {
            if (otherPlayer.getId() == selectedPlayer.getId()
                    || otherPlayer.getStatus() != PlayerStatus.ACTIVE) {
                continue;
            }

            int otherX = geometry.toPixelX(otherPlayer.getXCoordinate());
            int otherY = geometry.toPixelY(otherPlayer.getYCoordinate());
            double distance = distanceBetween(selectedPlayer, otherPlayer);
            boolean conflict = distance <= snapshot.getPrivateZone();
            graphics2D.setStroke(new BasicStroke(conflict ? 2.5f : 1f));
            graphics2D.setColor(conflict ? new Color(200, 45, 45) : new Color(80, 95, 110, 135));
            graphics2D.drawLine(selectedX, selectedY, otherX, otherY);
            drawDistanceLabel(graphics2D, selectedX, selectedY, otherX, otherY, distance, conflict);
        }
    }

    private void drawDistanceLabel(
            Graphics2D graphics2D,
            int startX,
            int startY,
            int endX,
            int endY,
            double distance,
            boolean conflict) {
        String label = String.format(Locale.ROOT, "%.1f m", distance);
        FontMetrics metrics = graphics2D.getFontMetrics();
        int labelX = (startX + endX) / 2 - metrics.stringWidth(label) / 2;
        int labelY = (startY + endY) / 2 - 3;
        int textWidth = metrics.stringWidth(label);
        int textHeight = metrics.getHeight();

        graphics2D.setColor(new Color(255, 255, 255, 220));
        graphics2D.fillRoundRect(labelX - 3, labelY - metrics.getAscent(), textWidth + 6, textHeight, 6, 6);
        graphics2D.setColor(conflict ? new Color(170, 25, 25) : new Color(45, 55, 65));
        graphics2D.drawString(label, labelX, labelY);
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

        if (selectedPlayerId != null && selectedPlayerId == player.getId()) {
            graphics2D.setStroke(new BasicStroke(2f));
            graphics2D.setColor(new Color(20, 25, 30));
            graphics2D.drawOval(
                    x - PLAYER_DIAMETER / 2 - 3,
                    y - PLAYER_DIAMETER / 2 - 3,
                    PLAYER_DIAMETER + 6,
                    PLAYER_DIAMETER + 6);
        }

        String label = Integer.toString(player.getId());
        FontMetrics metrics = graphics2D.getFontMetrics();
        graphics2D.setColor(new Color(30, 35, 40));
        graphics2D.drawString(
                label,
                x - metrics.stringWidth(label) / 2,
                y - PLAYER_DIAMETER / 2 - 5);
    }

    private void selectPlayerAt(int mouseX, int mouseY) {
        if (snapshot == null) {
            return;
        }

        FieldGeometry geometry = geometry();
        PlayerSnapshot closestPlayer = null;
        double closestDistance = Double.MAX_VALUE;
        for (PlayerSnapshot player : snapshot.getPlayers()) {
            if (player.getStatus() != PlayerStatus.ACTIVE) {
                continue;
            }
            int playerX = geometry.toPixelX(player.getXCoordinate());
            int playerY = geometry.toPixelY(player.getYCoordinate());
            double distance = Math.hypot(mouseX - playerX, mouseY - playerY);
            if (distance <= CLICK_RADIUS && distance < closestDistance) {
                closestPlayer = player;
                closestDistance = distance;
            }
        }

        if (closestPlayer != null) {
            selectedPlayerId = closestPlayer.getId();
            repaint();
            if (playerSelectionListener != null) {
                playerSelectionListener.accept(closestPlayer.getId());
            }
        }
    }

    private FieldGeometry geometry() {
        return FieldGeometry.fit(
                getWidth(),
                getHeight(),
                snapshot.getWidth(),
                snapshot.getHeight(),
                FIELD_MARGIN);
    }

    private PlayerSnapshot findPlayer(Integer playerId) {
        if (playerId == null) {
            return null;
        }
        for (PlayerSnapshot player : snapshot.getPlayers()) {
            if (player.getId() == playerId) {
                return player;
            }
        }
        return null;
    }

    private double distanceBetween(PlayerSnapshot firstPlayer, PlayerSnapshot secondPlayer) {
        return Math.hypot(
                firstPlayer.getXCoordinate() - secondPlayer.getXCoordinate(),
                firstPlayer.getYCoordinate() - secondPlayer.getYCoordinate());
    }

    private Color colorForPlayer(int playerId) {
        float hue = (playerId * 0.137f) % 1f;
        return Color.getHSBColor(hue, 0.65f, 0.82f);
    }
}
