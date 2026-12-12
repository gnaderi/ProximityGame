package com.gnaderi.proximitygame.game;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class UtilTest {

    @Test
    public void detectsConflictAtTwoMetres() {
        Player movingPlayer = playerAt(0, 0, 0, 2);
        Player otherPlayer = playerAt(1, 2, 0, 2);

        assertTrue(Util.haveConflict(movingPlayer, otherPlayer));
    }

    @Test
    public void doesNotDetectConflictBeyondTwoMetres() {
        Player movingPlayer = playerAt(0, 0, 0, 2);
        Player otherPlayer = playerAt(1, 3, 0, 2);

        assertFalse(Util.haveConflict(movingPlayer, otherPlayer));
    }

    private Player playerAt(int id, int xCoordinate, int yCoordinate, int privateZone) {
        Player player = new Player(id, privateZone, null);
        player.setxCoordinate(xCoordinate);
        player.setyCoordinate(yCoordinate);
        return player;
    }
}
