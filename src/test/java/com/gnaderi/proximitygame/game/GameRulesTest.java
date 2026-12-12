package com.gnaderi.proximitygame.game;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

public class GameRulesTest {

    @Test
    public void givesAtMostOneYellowCardForOneMovement() {
        Player movingPlayer = playerAt(0, 10, 10);
        Player firstNearbyPlayer = playerAt(1, 11, 10);
        Player secondNearbyPlayer = playerAt(2, 10, 11);
        Referee referee = refereeFor(movingPlayer, firstNearbyPlayer, secondNearbyPlayer);

        referee.checkPlayerMove(movingPlayer);

        assertEquals(1, movingPlayer.getNumberOfYellowCards());
        assertEquals(PlayerStatus.ACTIVE, movingPlayer.getStatus());
    }

    @Test
    public void returnsAfterFirstEjectionAndPermanentlyEjectsAfterSecond() {
        Player player = playerAt(0, 10, 10);
        Player otherPlayer = playerAt(1, 80, 80);
        Referee referee = refereeFor(player, otherPlayer);

        referee.finePlayer(player);
        referee.finePlayer(player);

        assertEquals(PlayerStatus.TEMPORARILY_EJECTED, player.getStatus());
        assertEquals(IPlayable.REENTRY_DELAY_SECONDS, player.getReentrySecondsRemaining());
        assertEquals(0, player.getNumberOfYellowCards());

        Random random = new Random(1L);
        for (int second = 1; second < IPlayable.REENTRY_DELAY_SECONDS; second++) {
            player.advanceEjection(random, 100, 100);
        }
        assertEquals(PlayerStatus.TEMPORARILY_EJECTED, player.getStatus());
        assertEquals(1, player.getReentrySecondsRemaining());

        player.advanceEjection(random, 100, 100);
        assertEquals(PlayerStatus.ACTIVE, player.getStatus());
        assertTrue(player.hasReturnedOnce());

        referee.finePlayer(player);
        referee.finePlayer(player);

        assertEquals(PlayerStatus.PERMANENTLY_EJECTED, player.getStatus());
        assertEquals(0, player.getReentrySecondsRemaining());
    }

    @Test
    public void declaresWinnerOnlyAfterOtherPlayersArePermanentlyEjected() {
        Player remainingPlayer = playerAt(0, 10, 10);
        Player otherPlayer = playerAt(1, 80, 80);
        Referee referee = refereeFor(remainingPlayer, otherPlayer);

        otherPlayer.temporarilyEject(IPlayable.REENTRY_DELAY_SECONDS);
        assertNull(referee.findWinner());

        otherPlayer.permanentlyEject();
        assertSame(remainingPlayer, referee.findWinner());
        assertFalse(remainingPlayer.hasReturnedOnce());
    }

    @Test
    public void movesEveryPlayerBeforeCheckingProximity() {
        Player firstPlayer = playerAt(0, 10, 10);
        Player secondPlayer = playerAt(1, 14, 10);
        Referee referee = new Referee(
                new Player[] {firstPlayer, secondPlayer},
                100,
                100,
                new SequenceRandom(0, 1));

        referee.tick();

        assertEquals(1, firstPlayer.getNumberOfYellowCards());
        assertEquals(1, secondPlayer.getNumberOfYellowCards());
    }

    @Test
    public void simultaneousFinalViolationsStillLeaveOneWinner() {
        Player firstPlayer = returnedPlayerAt(0, 10, 10);
        Player secondPlayer = returnedPlayerAt(1, 14, 10);
        Referee referee = new Referee(
                new Player[] {firstPlayer, secondPlayer},
                100,
                100,
                new SequenceRandom(0, 1));
        referee.finePlayer(firstPlayer);
        referee.finePlayer(secondPlayer);

        referee.tick();

        assertEquals(PlayerStatus.PERMANENTLY_EJECTED, firstPlayer.getStatus());
        assertEquals(PlayerStatus.ACTIVE, secondPlayer.getStatus());
        assertSame(secondPlayer, referee.findWinner());
    }

    private Referee refereeFor(Player... players) {
        return new Referee(players, 100, 100, new Random(2L));
    }

    private Player returnedPlayerAt(int id, int xCoordinate, int yCoordinate) {
        Player player = playerAt(id, xCoordinate, yCoordinate);
        player.temporarilyEject(1);
        player.advanceEjection(new Random(3L), 100, 100);
        player.placeAt(xCoordinate, yCoordinate);
        return player;
    }

    private Player playerAt(int id, int xCoordinate, int yCoordinate) {
        Player player = new Player(id, 2);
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
