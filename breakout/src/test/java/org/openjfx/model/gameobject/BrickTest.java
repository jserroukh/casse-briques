package org.openjfx.model.gameobject;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import org.openjfx.model.gameobject.Brick;
import org.openjfx.model.util.Size;
import org.openjfx.model.util.Spot;

public class BrickTest {
  
  @Test
  void When_InitializingBricks_Expect_BricksAsNotEmpty() {
    for (int i = 1; i <= 5; i++) {
      Brick.initializeBricks(i);
      assertFalse(Brick.getBricks().isEmpty());
    }
  }

  @Test
  void When_NewBrickCreated_Expect_IsAliveAsTrue() {
    Brick brick = new Brick();
    assertTrue(brick.isAlive());
  }

  @Test
  void When_BrickDestroyed_Expect_IsAliveAsFalse() {
    Brick brick = new Brick();
    brick.destroy();
    assertFalse(brick.isAlive());
  }

}
