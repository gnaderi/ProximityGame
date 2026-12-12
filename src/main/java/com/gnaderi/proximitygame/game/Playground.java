package com.gnaderi.proximitygame.game;

import java.util.Random;

public class Playground implements Runnable {
    private final int width;
    private final int height;
    private final Player[] players;
    private final Referee referee;

    public Playground(int width, int height, int numberOfPlayer, int privateZone) {
        this(width, height, numberOfPlayer, privateZone, new Random());
    }

    Playground(int width, int height, int numberOfPlayer, int privateZone, Random random) {
        if (width < 1 || height < 1 || numberOfPlayer <= 0 || privateZone <= 0 || random == null)
            throw new IllegalArgumentException("Invalid input data!");
        this.width = width;
        this.height = height;
        referee = new Referee(width, height);
        players = new Player[numberOfPlayer];
        for (int i = 0; i < numberOfPlayer; i++) {
            players[i] = new Player(i, privateZone, referee);
            players[i].setxCoordinate(random.nextInt(width));
            players[i].setyCoordinate(random.nextInt(height));
        }
        referee.setPlayers(players);

    }

    Player getPlayer(int index) {
        return players[index];
    }


    public void run() {
        Thread refereeThread = new Thread(referee,"Referee_Thread");
        refereeThread.start();
        for (int i = 0; i < players.length; i++) {
            Thread playerI = new Thread(players[i],"Player["+i+"]_Thread");
            playerI.start();
        }
    }
}
