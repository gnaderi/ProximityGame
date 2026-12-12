package com.gnaderi.proximitygame;

import com.gnaderi.proximitygame.game.Playground;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Random;

import static org.junit.Assert.assertTrue;

public class ConsoleGameRunnerTest {

    @Test
    public void reportsWinnerForCompletedConsoleGame() throws Exception {
        ByteArrayOutputStream outputBytes = new ByteArrayOutputStream();
        PrintStream output = new PrintStream(outputBytes, true, "UTF-8");
        ConsoleGameRunner runner = new ConsoleGameRunner(
                new Playground(12, 12, 10, 2, new Random(42L)),
                output,
                0);

        runner.run();

        String consoleOutput = outputBytes.toString("UTF-8");
        assertTrue(consoleOutput.contains("Proximity Game"));
        assertTrue(consoleOutput.contains("Winner"));
        assertTrue(consoleOutput.contains("Elapsed time"));
    }

    @Test
    public void printsProgressForLongRunningGame() throws Exception {
        ByteArrayOutputStream outputBytes = new ByteArrayOutputStream();
        PrintStream output = new PrintStream(outputBytes, true, "UTF-8");
        ConsoleGameRunner runner = new ConsoleGameRunner(
                new Playground(100, 100, 10, 2, new Random(7L)),
                output,
                0);

        runner.run();

        assertTrue(outputBytes.toString("UTF-8").contains("[60s] Active:"));
    }
}
