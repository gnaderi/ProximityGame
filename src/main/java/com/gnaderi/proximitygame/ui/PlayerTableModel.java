package com.gnaderi.proximitygame.ui;

import com.gnaderi.proximitygame.game.GameSnapshot;
import com.gnaderi.proximitygame.game.PlayerSnapshot;
import com.gnaderi.proximitygame.game.PlayerStatus;

import javax.swing.table.AbstractTableModel;
import java.util.Collections;
import java.util.List;

final class PlayerTableModel extends AbstractTableModel {
    private static final String[] COLUMNS = {"Player", "Status", "Cards", "Return", "Position"};

    private List<PlayerSnapshot> players = Collections.emptyList();
    private Integer winnerId;

    void setSnapshot(GameSnapshot snapshot) {
        players = snapshot.getPlayers();
        winnerId = snapshot.getWinnerId();
        fireTableDataChanged();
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
            default:
                throw new IllegalArgumentException("Unknown column " + columnIndex);
        }
    }
}
