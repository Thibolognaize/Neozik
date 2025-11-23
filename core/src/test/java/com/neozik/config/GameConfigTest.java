package com.neozik.config;

import com.neozik.config.GameConfig;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameConfigTest {

    @Test
    public void testScrollSpeedIsWithinBounds() {
        assertTrue(GameConfig.SCROLL_SPEED > 0.1f && GameConfig.SCROLL_SPEED <= 3,
            "SCROLL_SPEED doit être supérieur à 0.1 et inférieur ou egal à 3");
    }

    @Test
    public void testHitLineYIsCorrect() {
        assertEquals(98f, GameConfig.HIT_LINE_Y,
            "HIT_LINE_Y doit être égal à 98");
    }

    @Test
    public void testColumnXValues() {
        float[] expected = {0, 100, 200, 300};
        assertArrayEquals(GameConfig.COLUMN_X, expected,
            "COLUMN_X doit contenir les valeurs {0, 100, 200, 300}");
    }
}
