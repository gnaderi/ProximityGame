package com.gnaderi.proximitygame.game;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertEquals;

public class PlaygroundTest {

    @Test
    public void initializesPlayersAtRandomLocations() {
        SequenceRandom random = new SequenceRandom(12, 34, 56, 78);

        Playground playground = new Playground(100, 100, 2, 2, random);

        assertEquals(12, playground.getPlayer(0).getxCoordinate());
        assertEquals(34, playground.getPlayer(0).getyCoordinate());
        assertEquals(56, playground.getPlayer(1).getxCoordinate());
        assertEquals(78, playground.getPlayer(1).getyCoordinate());
        assertEquals(4, random.getCallCount());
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
            if (index >= values.length)
                throw new AssertionError("No random value configured for call " + index);

            int value = values[index++];
            if (value < 0 || value >= bound)
                throw new AssertionError("Random value " + value + " is outside bound " + bound);

            return value;
        }

        private int getCallCount() {
            return index;
        }
    }
}
