package com.gnaderi.proximitygame.game;

import java.util.Random;

public final class Player implements IPlayable {
    private final int id;
    private final int privateZone;

    private int numberOfYellowCards;
    private int xCoordinate;
    private int yCoordinate;
    private PlayerStatus status = PlayerStatus.ACTIVE;
    private boolean returnedOnce;
    private int reentrySecondsRemaining;

    public Player(int id, int privateZone) {
        if (id < 0 || privateZone <= 0) {
            throw new IllegalArgumentException("Invalid player data");
        }
        this.id = id;
        this.privateZone = privateZone;
    }

    @Override
    public void move(Random random, int width, int height) {
        if (!isActive()) {
            return;
        }

        switch (random.nextInt(4)) {
            case 0:
                xCoordinate++;
                break;
            case 1:
                xCoordinate--;
                break;
            case 2:
                yCoordinate++;
                break;
            default:
                yCoordinate--;
                break;
        }

        if (xCoordinate < 0 || xCoordinate >= width) {
            xCoordinate = random.nextInt(width);
        }
        if (yCoordinate < 0 || yCoordinate >= height) {
            yCoordinate = random.nextInt(height);
        }
    }

    @Override
    public void takeYellowCard() {
        if (isActive()) {
            numberOfYellowCards++;
        }
    }

    @Override
    public void advanceEjection(Random random, int width, int height) {
        if (status != PlayerStatus.TEMPORARILY_EJECTED) {
            return;
        }

        reentrySecondsRemaining--;
        if (reentrySecondsRemaining <= 0) {
            status = PlayerStatus.ACTIVE;
            returnedOnce = true;
            reentrySecondsRemaining = 0;
            placeAt(random.nextInt(width), random.nextInt(height));
        }
    }

    void temporarilyEject(int seconds) {
        status = PlayerStatus.TEMPORARILY_EJECTED;
        numberOfYellowCards = 0;
        reentrySecondsRemaining = seconds;
    }

    void permanentlyEject() {
        status = PlayerStatus.PERMANENTLY_EJECTED;
        reentrySecondsRemaining = 0;
    }

    void placeAt(int xCoordinate, int yCoordinate) {
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
    }

    public int getId() {
        return id;
    }

    public int getNumberOfYellowCards() {
        return numberOfYellowCards;
    }

    public int getXCoordinate() {
        return xCoordinate;
    }

    public int getYCoordinate() {
        return yCoordinate;
    }

    public int getPrivateZone() {
        return privateZone;
    }

    public PlayerStatus getStatus() {
        return status;
    }

    public boolean hasReturnedOnce() {
        return returnedOnce;
    }

    public int getReentrySecondsRemaining() {
        return reentrySecondsRemaining;
    }

    public boolean isActive() {
        return status == PlayerStatus.ACTIVE;
    }
}
