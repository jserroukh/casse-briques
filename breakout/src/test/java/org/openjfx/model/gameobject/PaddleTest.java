package org.openjfx.model.gameobject;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openjfx.model.gameobject.Paddle;
import org.openjfx.model.util.Size;
import org.openjfx.model.util.Spot;

public class PaddleTest {

  private Paddle paddle;

  @BeforeEach
  public void setUp() {
      // Initialisation d'un paddle avant chaque test
      paddle = new Paddle(new Spot(50, 50), new Size(100, 20));
  }

  @Test
  public void testPaddleInitialization() {
      // Vérifie que le paddle est correctement initialisé
      assertEquals(50, paddle.getSpot().getX(), "La position X du paddle doit être 50");
      assertEquals(50, paddle.getSpot().getY(), "La position Y du paddle doit être 50");
      assertEquals(100, paddle.getSize().getWidth(), "La largeur du paddle doit être 100");
      assertEquals(20, paddle.getSize().getHeight(), "La hauteur du paddle doit être 20");
  }
}
