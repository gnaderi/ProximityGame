package com.gnaderi.proximitygame;

import com.gnaderi.proximitygame.game.Playground;

public final class ConsoleLauncher {
    private static final int DEFAULT_WIDTH = 30;
    private static final int DEFAULT_HEIGHT = 30;
    private static final int DEFAULT_PLAYER_COUNT = 10;
    private static final int DEFAULT_PRIVATE_ZONE = 2;

    private ConsoleLauncher() {
    }

    public static void main(String[] args) {
        try {
            int[] configuration = parseConfiguration(args);
            Playground playground = new Playground(
                    configuration[0],
                    configuration[1],
                    configuration[2],
                    configuration[3]);
            new ConsoleGameRunner(playground, System.out).run();
        } catch (IllegalArgumentException exception) {
            System.err.println(exception.getMessage());
            printUsage();
        }
    }

    static int[] parseConfiguration(String[] args) {
        if (args.length == 0) {
            return new int[] {
                    DEFAULT_WIDTH,
                    DEFAULT_HEIGHT,
                    DEFAULT_PLAYER_COUNT,
                    DEFAULT_PRIVATE_ZONE
            };
        }
        if (args.length != 3 && args.length != 4) {
            throw new IllegalArgumentException("Expected zero, three, or four console arguments");
        }

        try {
            int width = positiveInteger(args[0], "width");
            int height = positiveInteger(args[1], "height");
            int players = positiveInteger(args[2], "players");
            int privateZone = args.length == 4
                    ? positiveInteger(args[3], "private zone")
                    : DEFAULT_PRIVATE_ZONE;
            return new int[] {width, height, players, privateZone};
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Console arguments must be whole numbers", exception);
        }
    }

    private static int positiveInteger(String value, String name) {
        int parsedValue = Integer.parseInt(value);
        if (parsedValue <= 0) {
            throw new IllegalArgumentException(name + " must be greater than zero");
        }
        return parsedValue;
    }

    private static void printUsage() {
        System.err.println("Usage:");
        System.err.println("  java -jar proximity-game.jar");
        System.err.println("  java -jar proximity-game.jar <width> <height> <players> [private-zone]");
        System.err.println("  java -jar proximity-game.jar --ui");
    }
}
