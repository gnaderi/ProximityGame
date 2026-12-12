package com.gnaderi.proximitygame.ui;

import com.gnaderi.proximitygame.game.GameSnapshot;
import com.gnaderi.proximitygame.game.PlayerSnapshot;
import com.gnaderi.proximitygame.game.Playground;
import org.junit.Test;

import java.util.Locale;

import static org.junit.Assert.assertEquals;

public class PlayerTableModelTest {

    @Test
    public void reportsDistanceFromSelectedPlayer() {
        GameSnapshot snapshot = new Playground(100, 100, 2, 2).getSnapshot();
        PlayerSnapshot selectedPlayer = snapshot.getPlayers().get(0);
        PlayerSnapshot otherPlayer = snapshot.getPlayers().get(1);
        PlayerTableModel model = new PlayerTableModel();
        model.setSnapshot(snapshot);
        model.setSelectedPlayerId(selectedPlayer.getId());

        double expectedDistance = Math.hypot(
                selectedPlayer.getXCoordinate() - otherPlayer.getXCoordinate(),
                selectedPlayer.getYCoordinate() - otherPlayer.getYCoordinate());

        assertEquals("Selected", model.getValueAt(0, 5));
        assertEquals(
                String.format(Locale.ROOT, "%.1f m", expectedDistance),
                model.getValueAt(1, 5));
    }
}
