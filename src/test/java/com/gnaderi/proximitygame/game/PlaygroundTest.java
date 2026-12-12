package com.gnaderi.proximitygame.game;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class PlaygroundTest {

    @Test
    public void initializesPlayersAtRandomLocations() {
        SequenceRandom random = new SequenceRandom(12, 34, 56, 78);

        Playground playground = new Playground(100, 100, 2, 2, random);

        assertEquals(12, playground.getPlayer(0).getXCoordinate());
        assertEquals(34, playground.getPlayer(0).getYCoordinate());
        assertEquals(56, playground.getPlayer(1).getXCoordinate());
        assertEquals(78, playground.getPlayer(1).getYCoordinate());
        assertEquals(4, random.getCallCount());
    }

    @Test
    public void completesGameWithoutBlocking() {
        Playground playground = new Playground(12, 12, 10, 2, new Random(42L));
        GameSnapshot snapshot = playground.getSnapshot();

        for (int tick = 0; tick < 10_000 && !snapshot.hasWinner(); tick++) {
            snapshot = playground.tick();
        }

        assertTrue("Expected a winner within 10,000 ticks", snapshot.hasWinner());
    }

    private static final class SequenceRandom extends Random {
        private static final long serialVersionUID = 1L;

        private final int[] values;
        private int index;

        private SequenceRandom(int... values) {
            this.values = values;
        }

        @Override
        public int nextInt(int bound) {
            if (index >= values.length) {
                throw new AssertionError("No random value configured for call " + index);
            }

            int value = values[index++];
            if (value < 0 || value >= bound) {
                throw new AssertionError("Random value " + value + " is outside bound " + bound);
            }

            return value;
        }

        private int getCallCount() {
            return index;
        }
    }
}
