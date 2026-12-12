package com.gnaderi.proximitygame;

import com.gnaderi.proximitygame.game.Playground;

import java.io.PrintStream;

public final class ConsoleLauncher {
    private static final int DEFAULT_WIDTH = 100;
    private static final int DEFAULT_HEIGHT = 100;
    private static final int DEFAULT_PLAYER_COUNT = 10;
    private static final int DEFAULT_PRIVATE_ZONE = 2;
    private static final int INVALID_ARGUMENT_EXIT_CODE = 2;

    private ConsoleLauncher() {
    }

    public static void main(String[] args) {
        int exitCode = run(args, System.out, System.err);
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }

    static int run(String[] args, PrintStream output, PrintStream error) {
        Playground playground;
        try {
            int[] configuration = parseConfiguration(args);
            playground = new Playground(
                    configuration[0],
                    configuration[1],
                    configuration[2],
                    configuration[3]);
        } catch (IllegalArgumentException exception) {
            error.println(exception.getMessage());
            printUsage(error);
            return INVALID_ARGUMENT_EXIT_CODE;
        }

        new ConsoleGameRunner(playground, output).run();
        return 0;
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

    private static void printUsage(PrintStream error) {
        error.println("Usage:");
        error.println("  java -jar target/proximity-game-1.0-SNAPSHOT.jar");
        error.println(
                "  java -jar target/proximity-game-1.0-SNAPSHOT.jar"
                        + " <width> <height> <players> [private-zone]");
        error.println("  java -jar target/proximity-game-1.0-SNAPSHOT.jar --ui");
    }
}
