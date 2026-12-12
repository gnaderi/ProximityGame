package com.gnaderi.proximitygame.ui;

import com.gnaderi.proximitygame.game.GameSnapshot;
import com.gnaderi.proximitygame.game.PlayerSnapshot;
import com.gnaderi.proximitygame.game.PlayerStatus;

import javax.swing.table.AbstractTableModel;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

final class PlayerTableModel extends AbstractTableModel {
    private static final String[] COLUMNS = {
            "Player", "Status", "Cards", "Return", "Position", "Distance"
    };

    private List<PlayerSnapshot> players = Collections.emptyList();
    private Integer winnerId;
    private Integer selectedPlayerId;

    void setSnapshot(GameSnapshot snapshot) {
        players = snapshot.getPlayers();
        winnerId = snapshot.getWinnerId();
        fireTableDataChanged();
    }

    void setSelectedPlayerId(Integer selectedPlayerId) {
        this.selectedPlayerId = selectedPlayerId;
        fireTableRowsUpdated(0, Math.max(0, players.size() - 1));
    }

    int getPlayerIdAt(int row) {
        return players.get(row).getId();
    }

    int findRowByPlayerId(int playerId) {
        for (int row = 0; row < players.size(); row++) {
            if (players.get(row).getId() == playerId) {
                return row;
            }
        }
        return -1;
    }

    @Override
    public int getRowCount() {
        return players.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNS.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMNS[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        PlayerSnapshot player = players.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return player.getId();
            case 1:
                return winnerId != null && winnerId == player.getId()
                        ? "Winner"
                        : player.getStatus().getDisplayName();
            case 2:
                return player.getYellowCards();
            case 3:
                return player.getStatus() == PlayerStatus.TEMPORARILY_EJECTED
                        ? player.getReentrySecondsRemaining() + "s"
                        : "-";
            case 4:
                return player.getStatus() == PlayerStatus.ACTIVE
                        ? "(" + player.getXCoordinate() + ", " + player.getYCoordinate() + ")"
                        : "-";
            case 5:
                return distanceFromSelectedPlayer(player);
            default:
                throw new IllegalArgumentException("Unknown column " + columnIndex);
        }
    }

    private String distanceFromSelectedPlayer(PlayerSnapshot player) {
        PlayerSnapshot selectedPlayer = findSelectedPlayer();
        if (selectedPlayer == null
                || selectedPlayer.getStatus() != PlayerStatus.ACTIVE
                || player.getStatus() != PlayerStatus.ACTIVE) {
            return "-";
        }
        if (player.getId() == selectedPlayer.getId()) {
            return "Selected";
        }

        double distance = Math.hypot(
                selectedPlayer.getXCoordinate() - player.getXCoordinate(),
                selectedPlayer.getYCoordinate() - player.getYCoordinate());
        return String.format(Locale.ROOT, "%.1f m", distance);
    }

    private PlayerSnapshot findSelectedPlayer() {
        if (selectedPlayerId == null) {
            return null;
        }
        for (PlayerSnapshot player : players) {
            if (player.getId() == selectedPlayerId) {
                return player;
            }
        }
        return null;
    }
}
