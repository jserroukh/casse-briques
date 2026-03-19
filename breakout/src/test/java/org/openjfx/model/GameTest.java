package org.openjfx.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.openjfx.model.gameobject.Paddle;
import org.openjfx.model.gameobject.Ball;
import org.openjfx.model.gameobject.Brick;
import org.openjfx.model.util.Spot;
import org.openjfx.model.util.Size;

class GameTest {

    @Test
    void testInitialScore() {
        assertEquals(0, Game.getScore());
    }

    @Test
    void testScoreIncrease() {
        assertEquals(0, Game.getScore());

        Game.increaseScore();
        assertEquals(10, Game.getScore());
    }

    @Test
    void testGameStartState() {
        assertFalse(Game.isGameStarted());
    }
}
