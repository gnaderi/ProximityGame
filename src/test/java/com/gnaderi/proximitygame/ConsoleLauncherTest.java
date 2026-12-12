package com.gnaderi.proximitygame;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ConsoleLauncherTest {

    @Test
    public void usesRequiredGameDefaultsWhenNoArgumentsAreProvided() {
        assertArrayEquals(
                new int[] {100, 100, 10, 2},
                ConsoleLauncher.parseConfiguration(new String[0]));
    }

    @Test
    public void parsesCustomConsoleConfiguration() {
        assertArrayEquals(
                new int[] {100, 80, 12, 3},
                ConsoleLauncher.parseConfiguration(new String[] {"100", "80", "12", "3"}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsIncompleteConsoleConfiguration() {
        ConsoleLauncher.parseConfiguration(new String[] {"100", "80"});
    }

    @Test
    public void returnsNonzeroStatusForInvalidConfiguration() throws Exception {
        ByteArrayOutputStream errorBytes = new ByteArrayOutputStream();
        PrintStream error = new PrintStream(errorBytes, true, "UTF-8");

        int exitCode = ConsoleLauncher.run(
                new String[] {"10", "10", "1", "2"},
                System.out,
                error);

        assertEquals(2, exitCode);
        assertTrue(errorBytes.toString("UTF-8").contains("At least two players"));
    }
}
