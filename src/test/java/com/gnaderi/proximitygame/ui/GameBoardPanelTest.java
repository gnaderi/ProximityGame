package com.gnaderi.proximitygame.ui;

import com.gnaderi.proximitygame.game.Playground;
import org.junit.Test;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.Assert.assertEquals;

public class GameBoardPanelTest {

    @Test
    public void sizesBoardToOneCellPerSquareMetre() throws Exception {
        AtomicReference<Dimension> preferredSize = new AtomicReference<Dimension>();

        SwingUtilities.invokeAndWait(() -> {
            GameBoardPanel panel = new GameBoardPanel();
            panel.setSnapshot(new Playground(100, 100, 10, 2).getSnapshot());
            preferredSize.set(panel.getPreferredSize());
        });

        assertEquals(new Dimension(670, 670), preferredSize.get());
    }

    @Test
    public void expandsConfiguredFieldWithoutStretchingCells() throws Exception {
        AtomicReference<Dimension> preferredSize = new AtomicReference<Dimension>();

        SwingUtilities.invokeAndWait(() -> {
            GameBoardPanel panel = new GameBoardPanel();
            panel.setSnapshot(new Playground(200, 120, 10, 2).getSnapshot());
            preferredSize.set(panel.getPreferredSize());
        });

        assertEquals(new Dimension(1270, 790), preferredSize.get());
    }

    @Test
    public void keepsBoardSizeFixedWhenContainerGetsLarger() throws Exception {
        AtomicReference<Dimension> boardSize = new AtomicReference<Dimension>();

        SwingUtilities.invokeAndWait(() -> {
            GameBoardPanel board = new GameBoardPanel();
            board.setSnapshot(new Playground(100, 100, 10, 2).getSnapshot());
            JPanel container = new JPanel(new GridBagLayout());
            container.add(board);
            container.setSize(1400, 1000);
            container.doLayout();
            boardSize.set(board.getSize());
        });

        assertEquals(new Dimension(670, 670), boardSize.get());
    }
}
