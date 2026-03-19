package org.openjfx.enums;

import java.util.Random;

import javafx.scene.paint.Color;

public enum BonusType { // énumération listant les types de bonus du jeu

  TWINBALL(Color.RED),PIERCING(Color.AQUAMARINE),MONEY(Color.YELLOW);
  

  private final Color color;

  private BonusType(Color color) {
    this.color = color;
  }

  public static BonusType getRandomType() { // renvoit un type de bonus aléatoire
    Random r = new Random();
    return values()[r.nextInt(values().length)];
  }

  public Color getColor() {
    return color;
  }
  
}
