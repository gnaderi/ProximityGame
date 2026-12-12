package com.gnaderi.proximitygame.ui;

public final class GameConfiguration {
    public static final int MIN_FIELD_SIZE = 10;
    public static final int MAX_FIELD_SIZE = 1000;
    public static final int MIN_PLAYERS = 2;
    public static final int MAX_PLAYERS = 100;
    public static final int MAX_PRIVATE_ZONE = 100;

    private final int width;
    private final int height;
    private final int playerCount;
    private final int privateZone;

    public GameConfiguration(int width, int height, int playerCount, int privateZone) {
        if (width < MIN_FIELD_SIZE || width > MAX_FIELD_SIZE) {
            throw new IllegalArgumentException("Field width must be between 10 and 1000 metres");
        }
        if (height < MIN_FIELD_SIZE || height > MAX_FIELD_SIZE) {
            throw new IllegalArgumentException("Field height must be between 10 and 1000 metres");
        }
        if (playerCount < MIN_PLAYERS || playerCount > MAX_PLAYERS) {
            throw new IllegalArgumentException("Player count must be between 2 and 100");
        }
        if (privateZone <= 0 || privateZone > MAX_PRIVATE_ZONE) {
            throw new IllegalArgumentException("Proximity radius must be between 1 and 100 metres");
        }
        if (privateZone >= Math.min(width, height)) {
            throw new IllegalArgumentException("Proximity radius must be smaller than both field dimensions");
        }

        this.width = width;
        this.height = height;
        this.playerCount = playerCount;
        this.privateZone = privateZone;
    }

    public static GameConfiguration defaultConfiguration() {
        return new GameConfiguration(100, 100, 10, 2);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getPlayerCount() {
        return playerCount;
    }

    public int getPrivateZone() {
        return privateZone;
    }
}
