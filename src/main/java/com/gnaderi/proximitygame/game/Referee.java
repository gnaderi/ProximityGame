package com.gnaderi.proximitygame.game;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class Referee implements IReferee, Runnable {
    private Player[] players;
    private final int width;
    private final int height;

    public Referee(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void setPlayers(Player[] players) {
        this.players = players;
    }

    public void returnOutPlayerToField(Player player) {
        Random random = new Random();

        if (player.getxCoordinate() > width || player.getxCoordinate() < 0) {
            player.setxCoordinate(random.nextInt(width));

        } else if (player.getyCoordinate() > height || player.getyCoordinate() < 0) {
            player.setyCoordinate(random.nextInt(height));
        }


    }

    public void finePlayer(Player player) {

        player.takeYellowCard();

        System.out.println("Player[" + player.getId() + "] get YELLOW_CARD as penalty!");

        if (player.getNumberOfYellowCard() >= 2) {
            if (!player.isHaveRedCard()) {
                player.setNumberOfYellowCard(0);
                player.setHaveRedCard(true);
                System.out.println("Player[" + player.getId() + "] get RED_CARD as penalty! And kicked out of field for 10 seconds!");
                kickOutPlayer(player);

            } else {
                player.setEjected(true);
                System.err.println("Player[" + player.getId() + "] kicked out from the match!");
                kickOutPlayer(player);
            }
        }

        findWinner();
    }

    public void kickOutPlayer(Player player) {
        Random random = new Random();
        player.waitOutSide();
        player.setxCoordinate(random.nextInt(width));
        player.setyCoordinate(random.nextInt(height));
    }

    public Player findWinner() {
        int wIndex = 0;
        int outPlayer = 0;
        Player winner = null;
        for (int i = 0; i < players.length; i++) {
            if (players[i].isEjected())
                outPlayer++;
            else
                wIndex = i;
        }
        if (outPlayer == players.length - 1) {
            winner = players[wIndex];

        }
        return winner;

    }

    public void run() {
        Player winner = null;
        while (winner == null) {
            winner = findWinner();
        }
        winner.setGameFinished(true);
        System.out.println(" ======================Winner Info====================== ");
        System.out.println("                  ID:  " + winner.getId());
        System.out.println("\n                  Have Red Card:  " + winner.isHaveRedCard());
        System.out.println("\n                  Number of Yellow Card:  " + winner.getNumberOfYellowCard());
        System.out.println("\n                  Is OutSide Of Field:  " + winner.isWaitingMode());
        System.out.println("\n                  Location(X,Y):  (" + winner.getxCoordinate() + "," + winner.getyCoordinate() + ")");


    }

    synchronized public void checkPlayerMove(Player player) {
        returnOutPlayerToField(player);
        for (int i = 0; i < players.length; i++) {
            if (players[i].isEjected() || players[i].isWaitingMode() || players[i].getId() == player.getId()||player.isEjected())
                continue;

            if (Util.haveConflict(player, players[i])) {
                finePlayer(player);
            }
        }
    }


}
