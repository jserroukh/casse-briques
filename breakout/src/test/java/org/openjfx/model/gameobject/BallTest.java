package org.openjfx.model.gameobject;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import org.openjfx.model.gameobject.Ball;
import org.openjfx.model.util.Size;
import org.openjfx.model.util.Spot;

public class BallTest {
  
  @Test
  void When_BallMove_Expect_LastCoreSpotMatchActualLastCoreSpot() {

    Ball ball = new Ball(new Spot(), new Size());
    Spot savedCoreSpot = ball.getCoreSpot();
    ball.move();
    assertEquals(ball.getCoreSpot().getX(), savedCoreSpot.getX());
    assertEquals(ball.getCoreSpot().getY(), savedCoreSpot.getY());

  }

  @Test
  void When_BallMoveMultipleTimes_Expect_PriorSpotsLimitedToThreshold() {

    Ball ball = new Ball(new Spot(), new Size());
    for (int i = 0; i < Ball.getPriorSpotsThreshold() + 10; i++) {
      ball.move();
    }
    assertEquals(ball.getPriorSpots().size(), Ball.getPriorSpotsThreshold());

  }

}
