package com.gnaderi.proximitygame.game;

public interface IPlayable {
    final static long MOVE_TIME_INTERVAL = 1000l;
    final static long REENTER_TIME_INTERVAL = 10000l;

    public void move();

    public void waitOutSide();

    public void takeYellowCard();
}
