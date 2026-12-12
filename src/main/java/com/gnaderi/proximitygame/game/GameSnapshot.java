package com.gnaderi.proximitygame.game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class GameSnapshot {
    private final int width;
    private final int height;
    private final int privateZone;
    private final int elapsedSeconds;
    private final List<PlayerSnapshot> players;
    private final Integer winnerId;

    GameSnapshot(int width, int height, int privateZone, int elapsedSeconds, Player[] players, Player winner) {
        this.width = width;
        this.height = height;
        this.privateZone = privateZone;
        this.elapsedSeconds = elapsedSeconds;

        List<PlayerSnapshot> snapshots = new ArrayList<PlayerSnapshot>(players.length);
        for (Player player : players) {
            snapshots.add(new PlayerSnapshot(player));
        }
        this.players = Collections.unmodifiableList(snapshots);
        winnerId = winner == null ? null : winner.getId();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getPrivateZone() {
        return privateZone;
    }

    public int getElapsedSeconds() {
        return elapsedSeconds;
    }

    public List<PlayerSnapshot> getPlayers() {
        return players;
    }

    public Integer getWinnerId() {
        return winnerId;
    }

    public boolean hasWinner() {
        return winnerId != null;
    }
}
