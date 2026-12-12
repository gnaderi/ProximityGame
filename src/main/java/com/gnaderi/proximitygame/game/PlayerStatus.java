package com.gnaderi.proximitygame.game;

public enum PlayerStatus {
    ACTIVE("Active"),
    TEMPORARILY_EJECTED("Waiting"),
    PERMANENTLY_EJECTED("Ejected");

    private final String displayName;

    PlayerStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
