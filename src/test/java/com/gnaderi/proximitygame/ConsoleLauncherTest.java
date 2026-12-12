package com.gnaderi.proximitygame;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;

public class ConsoleLauncherTest {

    @Test
    public void usesOriginalConsoleDefaultsWhenNoArgumentsAreProvided() {
        assertArrayEquals(
                new int[] {30, 30, 10, 2},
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
}
