package com.gnaderi.proximitygame.game;

public class Util {
    public static double computeDistance(int x, int y) {
        return Math.sqrt(x * x + y * y);
    }

    public static boolean haveConflict(Player movingPlayer, Player otherPlayer) {
        double xDistance = movingPlayer.getxCoordinate() - otherPlayer.getxCoordinate();
        double yDistance = movingPlayer.getyCoordinate() - otherPlayer.getyCoordinate();
        double distance = Math.hypot(xDistance, yDistance);

        return distance <= otherPlayer.getPrivateZone();
    }
}
