package com.gnaderi.proximitygame.game;

import java.util.Random;

public interface IPlayable {
    int MOVE_TIME_INTERVAL_MILLIS = 1000;
    int REENTRY_DELAY_SECONDS = 10;

    void move(Random random, int width, int height);

    void takeYellowCard();

    void advanceEjection(Random random, int width, int height);
}
