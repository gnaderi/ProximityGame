package com.gnaderi.proximitygame.game;

import java.util.Random;

public final class Playground {
    private final int width;
    private final int height;
    private final int privateZone;
    private final Player[] players;
    private final Referee referee;
    private int elapsedSeconds;

    public Playground(int width, int height, int numberOfPlayers, int privateZone) {
        this(width, height, numberOfPlayers, privateZone, new Random());
    }

    public Playground(int width, int height, int numberOfPlayers, int privateZone, Random random) {
        if (width <= 0 || height <= 0 || random == null) {
            throw new IllegalArgumentException("Field dimensions and random source must be valid");
        }
        if (numberOfPlayers < 2) {
            throw new IllegalArgumentException("At least two players are required");
        }
        if (privateZone <= 0 || privateZone >= Math.min(width, height)) {
            throw new IllegalArgumentException("Proximity radius must fit inside the field");
        }

        this.width = width;
        this.height = height;
        this.privateZone = privateZone;
        players = new Player[numberOfPlayers];

        for (int index = 0; index < numberOfPlayers; index++) {
            Player player = new Player(index, privateZone);
            player.placeAt(random.nextInt(width), random.nextInt(height));
            players[index] = player;
        }

        referee = new Referee(players, width, height, random);
    }

    public GameSnapshot tick() {
        if (referee.findWinner() == null) {
            referee.tick();
            elapsedSeconds++;
        }
        return getSnapshot();
    }

    public GameSnapshot getSnapshot() {
        return new GameSnapshot(
                width,
                height,
                privateZone,
                elapsedSeconds,
                players,
                referee.findWinner());
    }

    Player getPlayer(int index) {
        return players[index];
    }

    Referee getReferee() {
        return referee;
    }
}
