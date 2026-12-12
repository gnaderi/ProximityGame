package com.gnaderi.proximitygame.ui;

import com.gnaderi.proximitygame.game.IPlayable;

public enum GameSpeed {
    REAL_TIME(1, "1\u00d7"),
    FIVE_TIMES(5, "5\u00d7"),
    TEN_TIMES(10, "10\u00d7"),
    TWENTY_TIMES(20, "20\u00d7");

    private final int multiplier;
    private final String displayName;

    GameSpeed(int multiplier, String displayName) {
        this.multiplier = multiplier;
        this.displayName = displayName;
    }

    public int getTimerDelayMillis() {
        return IPlayable.MOVE_TIME_INTERVAL_MILLIS / multiplier;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
