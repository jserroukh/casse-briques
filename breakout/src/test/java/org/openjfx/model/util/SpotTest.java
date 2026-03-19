package org.openjfx.model.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.openjfx.model.util.Spot;

public class SpotTest {

  @Test
  void When_SettingSpotWithInt_Expect_SpotCoordinatesMatchGivenCoordinates() {
    Spot spot = new Spot();
    int x = 200;
    int y = 300;
    spot.setSpot(x, y);
    assertEquals(spot.getIntX(), x);
    assertEquals(spot.getIntY(), y);
  }

  @Test
  void When_SettingSpotXWithInt_Expect_SpotXMatchGivenX() {
    Spot spot = new Spot();
    int x = 200;
    spot.setX(x);
    assertEquals(spot.getIntX(), x);
  }

  @Test
  void When_SettingSpotYWithInt_Expect_SpotYMatchGivenY() {
    Spot spot = new Spot();
    int y = 300;
    spot.setY(y);
    assertEquals(spot.getIntY(), y);
  }

}
