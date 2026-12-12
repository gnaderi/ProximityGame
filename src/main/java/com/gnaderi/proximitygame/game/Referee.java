package com.gnaderi.proximitygame.game;

import java.util.Random;

public final class Referee implements IReferee {
    private final Player[] players;
    private final int width;
    private final int height;
    private final Random random;

    public Referee(Player[] players, int width, int height, Random random) {
        if (players == null || players.length == 0 || width <= 0 || height <= 0 || random == null) {
            throw new IllegalArgumentException("Invalid referee data");
        }
        this.players = players;
        this.width = width;
        this.height = height;
        this.random = random;
    }

    @Override
    public void tick() {
        if (findWinner() != null) {
            return;
        }

        for (Player player : players) {
            player.advanceEjection(random, width, height);
        }
        for (Player player : players) {
            if (player.isActive()) {
                player.move(random, width, height);
            }
        }

        boolean[] proximityViolations = new boolean[players.length];
        for (int index = 0; index < players.length; index++) {
            proximityViolations[index] = players[index].isActive() && hasConflict(players[index]);
        }
        for (int index = 0; index < players.length; index++) {
            if (proximityViolations[index]) {
                finePlayer(players[index]);
            }
        }
    }

    @Override
    public void finePlayer(Player player) {
        if (!player.isActive()) {
            return;
        }

        player.takeYellowCard();
        if (player.getNumberOfYellowCards() < 2) {
            return;
        }

        if (player.hasReturnedOnce()) {
            if (remainingPlayerCount() > 1) {
                player.permanentlyEject();
            }
        } else {
            player.temporarilyEject(IPlayable.REENTRY_DELAY_SECONDS);
        }
    }

    @Override
    public Player findWinner() {
        Player candidate = null;
        int remainingPlayers = 0;

        for (Player player : players) {
            if (player.getStatus() != PlayerStatus.PERMANENTLY_EJECTED) {
                candidate = player;
                remainingPlayers++;
            }
        }

        return remainingPlayers == 1 ? candidate : null;
    }

    private int remainingPlayerCount() {
        int remainingPlayers = 0;
        for (Player player : players) {
            if (player.getStatus() != PlayerStatus.PERMANENTLY_EJECTED) {
                remainingPlayers++;
            }
        }
        return remainingPlayers;
    }

    @Override
    public void checkPlayerMove(Player player) {
        if (player.isActive() && hasConflict(player)) {
            finePlayer(player);
        }
    }

    private boolean hasConflict(Player player) {
        for (Player otherPlayer : players) {
            if (otherPlayer == player || !otherPlayer.isActive()) {
                continue;
            }
            if (Util.haveConflict(player, otherPlayer)) {
                return true;
            }
        }
        return false;
    }
}
