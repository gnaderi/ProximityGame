package com.gnaderi.proximitygame.game;

public final class Util {
    private Util() {
    }

    public static double computeDistance(int x, int y) {
        return Math.hypot(x, y);
    }

    public static boolean haveConflict(Player movingPlayer, Player otherPlayer) {
        int xDistance = movingPlayer.getXCoordinate() - otherPlayer.getXCoordinate();
        int yDistance = movingPlayer.getYCoordinate() - otherPlayer.getYCoordinate();
        return computeDistance(xDistance, yDistance) <= otherPlayer.getPrivateZone();
    }
}
