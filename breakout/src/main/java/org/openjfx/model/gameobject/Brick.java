package org.openjfx.model.gameobject;

import org.openjfx.enums.BonusType;
import org.openjfx.model.Game;
import org.openjfx.model.util.Segment;
import org.openjfx.model.util.Size;
import org.openjfx.model.util.Spot;
import org.openjfx.view.RectangleView;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.imageio.ImageIO;
import javafx.scene.paint.Color;

public class Brick extends GameObject {

  private static ArrayList<Brick> bricks = new ArrayList<>(); // liste contenant tous les objects
  private boolean alive = true;

  private static int nbBonus; // pourrait être modifié ingame
  private boolean isBonus = false;
  private BonusType bonusType;
  private Game game; // Référence à l'instance de Game

  private Segment segTop, segBottom, segLeft, segRight;

  public Brick(Spot spot, Size size, Color color) {

    super(spot, size);
    this.color = color;

    // Crée un segment par côté à partir de size et de spot
    segTop = new Segment(spot.getX(), spot.getY(), spot.getX() + size.getWidth(), spot.getY());
    segBottom = new Segment(spot.getX(), spot.getY() + size.getHeight(), spot.getX() + size.getWidth(), spot.getY() + size.getHeight());
    segLeft = new Segment(spot.getX(), spot.getY(), spot.getX(), spot.getY() + size.getHeight());
    segRight = new Segment(spot.getX() + size.getWidth(), spot.getY(), spot.getX() + size.getWidth(), spot.getY() + size.getHeight());

    bricks.add(this); // ajout de la brique à la liste des briques

  }

  public Brick() {
    this(new Spot(), new Size(), Color.WHITE);
  }

  @Override
  public void render() {
    if (alive) {
      new RectangleView().render(this);
    }
  }

  public static void initializeBricks(int level) { // génère le motif de briques

    bricks = new ArrayList<>();

    try {

      // Importe une image aléatoire
      int imageNumber = (int) (Math.random() * 5) + 1; // Génère un entier entre 1 et 5 (inclus)
      File inputFile = new File("src/main/resources/org/openjfx/level_images/image" + imageNumber + ".jpg");
      BufferedImage originalImage = ImageIO.read(inputFile);
      if (originalImage == null) {
        throw new IOException();
      }

      int targetWidth = level * 5; // largeur du motif de briques (ex: 5 briques)
      double downsizingFactor = originalImage.getWidth() / targetWidth;
      int targetHeight = (int) (originalImage.getHeight() / downsizingFactor);
      int brickSize = (int) ((900 - targetWidth * 2) / targetWidth);

      // Redimensionne l'image
      BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, originalImage.getType());
      Graphics2D g2d = resizedImage.createGraphics();
      g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
      g2d.drawImage(originalImage, 0, 0, targetWidth, targetHeight, null);
      g2d.dispose();
    
      for (int x = 0; x < targetWidth; x++) {
        for (int y = 0; y < targetHeight; y++) { // Pour chaque pixel de l'image redimensionnée...

          int rgb = resizedImage.getRGB(x, y); // extrait la couleur d'un pixel (x, y) de l'image redimensionnée
          int red = (rgb >> 16) & 0xFF;
          int green = (rgb >> 8) & 0xFF;
          int blue = rgb & 0xFF;

          new Brick( // crée une brique de la couleur du pixel, positionnée au même endroit
            new Spot(50 + x * (brickSize + 2), 50 + y * (brickSize + 2)),
            new Size(brickSize, brickSize),
            Color.rgb(red, green, blue)
          );

        }
      }

    } catch (IOException e) {
      e.printStackTrace();
    }

    setBonus();

  }

  public static void setBonus() { // Attribut un bonus à une fraction des briques
    
    nbBonus = bricks.size() / 2;
    List<Integer> indices = new ArrayList<>(); // liste contenant les indices des briques
    for (int i = 0; i < bricks.size(); i++) {
      indices.add(i);
    }
    Collections.shuffle(indices);
    for (int i = 0; i < nbBonus; i++) { // après mélange, attribut un bonus aux nbBonus premières briques
      bricks.get(indices.get(i)).isBonus = true;
      bricks.get(indices.get(i)).bonusType = BonusType.getRandomType();
    }

  }
  
  public void destroy() {
    alive = false;
    if (isBonus) {
      new Bonus(this.coreSpot, bonusType,game);
    }else{
      if (shouldGiveMoneyBonus()) {
        createMoneyBonus();
      }
    }
    if (areAllBricksDestroyed()) { // passe au niveau suivant si toutes les briques ont été détruites
      Game.nextLevel();
    }
  }

  public static boolean areAllBricksDestroyed() { // renvoit faux si la moindre brique est toujours vivante
    for (Brick brick : bricks) {
      if (brick.isAlive()) {
        return false;
      }
    }
    return true;
  }

  public static void clearBricks() {
    bricks.clear();
  }

  private boolean shouldGiveMoneyBonus() {
    //Probabilité de tomber sur un bonus d'argent
    return Math.random() < 0.2; // 20% de chance de donner un bonus de monnaie
  }

  private void createMoneyBonus() {
    // Crée un bonus de type MONEY à la position de la brique
    Bonus moneyBonus = new Bonus(this.coreSpot, BonusType.MONEY,game);
  }
  
  public boolean isAlive() {
    return alive;
  }
  
  public Segment getSegTop() { return segTop; }
  public Segment getSegBottom() { return segBottom; }
  public Segment getSegLeft() { return segLeft; }
  public Segment getSegRight() { return segRight; }

  public static ArrayList<Brick> getBricks() {
    return bricks;
  }
}
