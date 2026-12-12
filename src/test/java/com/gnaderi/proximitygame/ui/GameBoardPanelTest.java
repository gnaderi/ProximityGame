package com.gnaderi.proximitygame.ui;

import com.gnaderi.proximitygame.game.Playground;
import org.junit.Test;

import javax.swing.SwingUtilities;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class GameBoardPanelTest {

    @Test
    public void expandsGridWhenPanelGetsLarger() throws Exception {
        AtomicReference<FieldGeometry> smallerGeometry = new AtomicReference<FieldGeometry>();
        AtomicReference<FieldGeometry> largerGeometry = new AtomicReference<FieldGeometry>();

        SwingUtilities.invokeAndWait(() -> {
            GameBoardPanel panel = new GameBoardPanel();
            panel.setSnapshot(new Playground(100, 100, 10, 2).getSnapshot());
            panel.setSize(800, 600);
            smallerGeometry.set(panel.geometry());
            panel.setSize(1200, 1000);
            largerGeometry.set(panel.geometry());
        });

        assertTrue(
                largerGeometry.get().getPixelsPerMetre()
                        > smallerGeometry.get().getPixelsPerMetre());
        assertEquals(
                largerGeometry.get().getPixelWidth(),
                largerGeometry.get().getPixelHeight());
    }

    @Test
    public void keepsHorizontalAndVerticalMetreScaleEqual() throws Exception {
        AtomicReference<FieldGeometry> geometry = new AtomicReference<FieldGeometry>();

        SwingUtilities.invokeAndWait(() -> {
            GameBoardPanel panel = new GameBoardPanel();
            panel.setSnapshot(new Playground(100, 100, 10, 2).getSnapshot());
            panel.setSize(900, 700);
            geometry.set(panel.geometry());
        });

        int horizontalTenMetres = geometry.get().gridLineX(10) - geometry.get().gridLineX(0);
        int verticalTenMetres = geometry.get().gridLineY(10) - geometry.get().gridLineY(0);
        assertEquals(horizontalTenMetres, verticalTenMetres);
    }
}
