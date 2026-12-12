package com.gnaderi.proximitygame.game;

public final class PlayerSnapshot {
    private final int id;
    private final int xCoordinate;
    private final int yCoordinate;
    private final int yellowCards;
    private final PlayerStatus status;
    private final int reentrySecondsRemaining;

    PlayerSnapshot(Player player) {
        id = player.getId();
        xCoordinate = player.getXCoordinate();
        yCoordinate = player.getYCoordinate();
        yellowCards = player.getNumberOfYellowCards();
        status = player.getStatus();
        reentrySecondsRemaining = player.getReentrySecondsRemaining();
    }

    public int getId() {
        return id;
    }

    public int getXCoordinate() {
        return xCoordinate;
    }

    public int getYCoordinate() {
        return yCoordinate;
    }

    public int getYellowCards() {
        return yellowCards;
    }

    public PlayerStatus getStatus() {
        return status;
    }

    public int getReentrySecondsRemaining() {
        return reentrySecondsRemaining;
    }
}
