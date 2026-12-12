package com.gnaderi.proximitygame.ui;

import com.gnaderi.proximitygame.game.GameSnapshot;
import com.gnaderi.proximitygame.game.PlayerSnapshot;
import com.gnaderi.proximitygame.game.Playground;
import org.junit.Test;

import javax.swing.SwingUtilities;
import java.awt.event.MouseEvent;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.Assert.assertEquals;

public class GameBoardPanelTest {

    @Test
    public void selectsPlayerAtRenderedCoordinate() throws Exception {
        AtomicInteger selectedPlayerId = new AtomicInteger(-1);

        SwingUtilities.invokeAndWait(() -> {
            GameSnapshot snapshot = new Playground(100, 100, 10, 2).getSnapshot();
            PlayerSnapshot player = snapshot.getPlayers().get(0);
            GameBoardPanel panel = new GameBoardPanel();
            panel.setSize(800, 600);
            panel.setSnapshot(snapshot);
            panel.setPlayerSelectionListener(selectedPlayerId::set);
            FieldGeometry geometry = FieldGeometry.fit(800, 600, 100, 100, 35);

            panel.dispatchEvent(new MouseEvent(
                    panel,
                    MouseEvent.MOUSE_CLICKED,
                    System.currentTimeMillis(),
                    0,
                    geometry.toPixelX(player.getXCoordinate()),
                    geometry.toPixelY(player.getYCoordinate()),
                    1,
                    false));
        });

        assertEquals(0, selectedPlayerId.get());
    }
}
