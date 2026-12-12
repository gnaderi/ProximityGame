package com.gnaderi.proximitygame.game;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertEquals;

public class PlayerMovementTest {

    @Test
    public void movesExactlyOneMetreInEachCardinalDirection() {
        assertMove(0, 6, 5);
        assertMove(1, 4, 5);
        assertMove(2, 5, 6);
        assertMove(3, 5, 4);
    }

    @Test
    public void relocatesBothCoordinatesAfterLeavingField() {
        Player player = playerAt(0, 5);

        player.move(new SequenceRandom(1, 7, 8), 10, 10);

        assertEquals(7, player.getXCoordinate());
        assertEquals(8, player.getYCoordinate());
    }

    private void assertMove(int direction, int expectedX, int expectedY) {
        Player player = playerAt(5, 5);

        player.move(new SequenceRandom(direction), 10, 10);

        assertEquals(expectedX, player.getXCoordinate());
        assertEquals(expectedY, player.getYCoordinate());
    }

    private Player playerAt(int xCoordinate, int yCoordinate) {
        Player player = new Player(0, 2);
        player.placeAt(xCoordinate, yCoordinate);
        return player;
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
    }
}
