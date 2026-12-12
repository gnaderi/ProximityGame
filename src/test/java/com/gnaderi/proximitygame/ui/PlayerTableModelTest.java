package com.gnaderi.proximitygame.ui;

import com.gnaderi.proximitygame.game.GameSnapshot;
import com.gnaderi.proximitygame.game.PlayerSnapshot;
import com.gnaderi.proximitygame.game.Playground;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PlayerTableModelTest {

    @Test
    public void reportsPlayerStatusCardsAndPosition() {
        GameSnapshot snapshot = new Playground(100, 100, 2, 2).getSnapshot();
        PlayerSnapshot player = snapshot.getPlayers().get(0);
        PlayerTableModel model = new PlayerTableModel();
        model.setSnapshot(snapshot);

        assertEquals(5, model.getColumnCount());
        assertEquals(player.getId(), model.getValueAt(0, 0));
        assertEquals("Active", model.getValueAt(0, 1));
        assertEquals(0, model.getValueAt(0, 2));
        assertEquals(
                "(" + player.getXCoordinate() + ", " + player.getYCoordinate() + ")",
                model.getValueAt(0, 4));
    }
}
