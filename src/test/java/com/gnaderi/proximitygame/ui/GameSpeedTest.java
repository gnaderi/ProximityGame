package com.gnaderi.proximitygame.ui;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class GameSpeedTest {

    @Test
    public void convertsSimulationSpeedToTimerDelay() {
        assertEquals(1000, GameSpeed.REAL_TIME.getTimerDelayMillis());
        assertEquals(200, GameSpeed.FIVE_TIMES.getTimerDelayMillis());
        assertEquals(100, GameSpeed.TEN_TIMES.getTimerDelayMillis());
        assertEquals(50, GameSpeed.TWENTY_TIMES.getTimerDelayMillis());
    }
}
