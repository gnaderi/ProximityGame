package com.gnaderi.proximitygame;

import com.gnaderi.proximitygame.game.Playground;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.assertTrue;

public class ConsoleGameRunnerTest {

    @Test
    public void reportsWinnerForCompletedConsoleGame() throws Exception {
        ByteArrayOutputStream outputBytes = new ByteArrayOutputStream();
        PrintStream output = new PrintStream(outputBytes, true, "UTF-8");
        ConsoleGameRunner runner = new ConsoleGameRunner(
                new Playground(10, 10, 1, 2),
                output,
                0);

        runner.run();

        String consoleOutput = outputBytes.toString("UTF-8");
        assertTrue(consoleOutput.contains("Proximity Game"));
        assertTrue(consoleOutput.contains("Winner"));
        assertTrue(consoleOutput.contains("Player: 0"));
    }
}
