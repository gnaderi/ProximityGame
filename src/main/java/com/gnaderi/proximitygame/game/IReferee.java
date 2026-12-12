package com.gnaderi.proximitygame.game;

public interface IReferee {

    public void finePlayer(Player player);

    public Player findWinner();

    public void checkPlayerMove(Player player);

    public void returnOutPlayerToField(Player player);

}
