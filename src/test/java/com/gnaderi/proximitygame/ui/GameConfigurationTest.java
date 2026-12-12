package com.gnaderi.proximitygame.ui;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class GameConfigurationTest {

    @Test
    public void providesStandardGameDefaults() {
        GameConfiguration configuration = GameConfiguration.defaultConfiguration();

        assertEquals(100, configuration.getWidth());
        assertEquals(100, configuration.getHeight());
        assertEquals(10, configuration.getPlayerCount());
        assertEquals(2, configuration.getPrivateZone());
    }

    @Test
    public void acceptsCustomGameSettings() {
        GameConfiguration configuration = new GameConfiguration(200, 120, 25, 5);

        assertEquals(200, configuration.getWidth());
        assertEquals(120, configuration.getHeight());
        assertEquals(25, configuration.getPlayerCount());
        assertEquals(5, configuration.getPrivateZone());
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsRadiusThatDoesNotFitInsideField() {
        new GameConfiguration(20, 20, 10, 20);
    }
}
