package org.openjfx.model.gameobject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.enums.BonusType;
import org.openjfx.model.Game;
import org.openjfx.model.util.Spot;

import static org.junit.jupiter.api.Assertions.*;

public class BonusTest {

    private Bonus bonus;

    @BeforeEach
    public void setUp() {
        // Initialisation d'un bonus avant chaque test
        bonus = new Bonus(new Spot(50, 50), BonusType.TWINBALL, null);
    }

    @Test
    public void testProvideBonus() {
        // Vérifie que le bonus est fourni correctement
        bonus.provideBonus();
        assertDoesNotThrow(() -> bonus.provideBonus());
    }
}