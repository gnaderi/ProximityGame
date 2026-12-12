package com.gnaderi.proximitygame;

import com.gnaderi.proximitygame.game.GameSnapshot;
import com.gnaderi.proximitygame.game.IPlayable;
import com.gnaderi.proximitygame.game.PlayerSnapshot;
import com.gnaderi.proximitygame.game.PlayerStatus;
import com.gnaderi.proximitygame.game.Playground;

import java.io.PrintStream;

public final class ConsoleGameRunner {
    private final Playground playground;
    private final PrintStream output;
    private final long tickIntervalMillis;

    public ConsoleGameRunner(Playground playground, PrintStream output) {
        this(playground, output, IPlayable.MOVE_TIME_INTERVAL_MILLIS);
    }

    ConsoleGameRunner(Playground playground, PrintStream output, long tickIntervalMillis) {
        if (playground == null || output == null || tickIntervalMillis < 0) {
            throw new IllegalArgumentException("Invalid console runner data");
        }
        this.playground = playground;
        this.output = output;
        this.tickIntervalMillis = tickIntervalMillis;
    }

    public void run() {
        GameSnapshot previous = playground.getSnapshot();
        printStart(previous);

        while (!previous.hasWinner()) {
            if (!waitForNextTick()) {
                return;
            }

            GameSnapshot current = playground.tick();
            printEvents(previous, current);
            if (!current.hasWinner() && current.getElapsedSeconds() % 60 == 0) {
                printProgress(current);
            }
            previous = current;
        }

        printWinner(previous);
    }

    private boolean waitForNextTick() {
        try {
            Thread.sleep(tickIntervalMillis);
            return true;
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            output.println("Game interrupted.");
            return false;
        }
    }

    private void printStart(GameSnapshot snapshot) {
        output.println("======================== Proximity Game ========================");
        output.println("Field: " + snapshot.getWidth() + "m x " + snapshot.getHeight() + "m");
        output.println("Players: " + snapshot.getPlayers().size());
        for (PlayerSnapshot player : snapshot.getPlayers()) {
            output.println(
                    "Player[" + player.getId() + "] starts at ("
                            + player.getXCoordinate() + ", "
                            + player.getYCoordinate() + ")");
        }
        output.println("Game started.");
    }

    private void printEvents(GameSnapshot previous, GameSnapshot current) {
        for (PlayerSnapshot currentPlayer : current.getPlayers()) {
            PlayerSnapshot previousPlayer = previous.getPlayers().get(currentPlayer.getId());
            if (currentPlayer.getStatus() == PlayerStatus.ACTIVE
                    && currentPlayer.getYellowCards() > previousPlayer.getYellowCards()) {
                printYellowCard(currentPlayer);
            }

            if (previousPlayer.getStatus() == PlayerStatus.ACTIVE
                    && currentPlayer.getStatus() == PlayerStatus.TEMPORARILY_EJECTED) {
                printYellowCard(currentPlayer);
                output.println(
                        "Player[" + currentPlayer.getId()
                                + "] waits outside for "
                                + currentPlayer.getReentrySecondsRemaining()
                                + " seconds.");
            } else if (previousPlayer.getStatus() == PlayerStatus.TEMPORARILY_EJECTED
                    && currentPlayer.getStatus() == PlayerStatus.ACTIVE) {
                output.println(
                        "Player[" + currentPlayer.getId() + "] returns at ("
                                + currentPlayer.getXCoordinate() + ", "
                                + currentPlayer.getYCoordinate() + ").");
            } else if (previousPlayer.getStatus() == PlayerStatus.ACTIVE
                    && currentPlayer.getStatus() == PlayerStatus.PERMANENTLY_EJECTED) {
                printYellowCard(currentPlayer);
                output.println("Player[" + currentPlayer.getId() + "] is permanently ejected.");
            }
        }
    }

    private void printYellowCard(PlayerSnapshot player) {
        output.println("Player[" + player.getId() + "] receives a yellow card.");
    }

    private void printProgress(GameSnapshot snapshot) {
        int activePlayers = 0;
        int waitingPlayers = 0;
        int ejectedPlayers = 0;
        for (PlayerSnapshot player : snapshot.getPlayers()) {
            if (player.getStatus() == PlayerStatus.ACTIVE) {
                activePlayers++;
            } else if (player.getStatus() == PlayerStatus.TEMPORARILY_EJECTED) {
                waitingPlayers++;
            } else {
                ejectedPlayers++;
            }
        }
        output.println(
                "[" + snapshot.getElapsedSeconds() + "s] Active: " + activePlayers
                        + ", waiting: " + waitingPlayers
                        + ", ejected: " + ejectedPlayers);
    }

    private void printWinner(GameSnapshot snapshot) {
        PlayerSnapshot winner = snapshot.getPlayers().get(snapshot.getWinnerId());
        output.println("========================== Winner ==============================");
        output.println("Player: " + winner.getId());
        output.println("Yellow cards: " + winner.getYellowCards());
        output.println("Location: (" + winner.getXCoordinate() + ", " + winner.getYCoordinate() + ")");
        output.println("Elapsed time: " + snapshot.getElapsedSeconds() + " seconds");
    }
}
