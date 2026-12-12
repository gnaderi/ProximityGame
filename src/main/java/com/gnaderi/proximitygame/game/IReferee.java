package com.gnaderi.proximitygame.game;

public interface IReferee {
    void tick();

    void finePlayer(Player player);

    Player findWinner();

    void checkPlayerMove(Player player);
}
