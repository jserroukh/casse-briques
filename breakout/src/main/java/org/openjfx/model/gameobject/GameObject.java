package org.openjfx.model.gameobject;

import java.util.ArrayList;

import org.openjfx.model.util.Size;
import org.openjfx.model.util.Spot;

import javafx.scene.paint.Color;

public abstract class GameObject implements GameObjectModel {

  protected Spot spot; // coordonnées du coin supérieur gauche de l'object
  protected Spot coreSpot; // coordonnées du centre de l'object
  protected Size size; // dimensions de l'object (largeur et hauteur)
  protected Color color; // couleur de l'object (provient bien de javafx.scene.paint.Color)

  protected static ArrayList<GameObject> gameObjects = new ArrayList<>();

  public GameObject(Spot spot, Size size) {
    this.spot = spot;
    this.coreSpot = new Spot();
    this.size = size;
    color = Color.WHITE; // couleur blanche par défaut
    updateCoreSpot();
    gameObjects.add(this);
  }

  public void setCoreSpot(Spot coreSpot) {
    this.coreSpot = coreSpot;
    spot.setSpot(
      coreSpot.getX() - size.getWidth() * 0.5,
      coreSpot.getY() - size.getHeight() * 0.5
    );
  }

  protected void updateCoreSpot() { // met à jour les coordonnées du centre de l'object
    coreSpot.setSpot(
      spot.getX() + size.getWidth() * 0.5,
      spot.getY() + size.getHeight() * 0.5
    );
  }

  public abstract void render();

  public static void renderAll() {
    for (GameObject o : gameObjects) {
      o.render();
    }
  }

  protected boolean collide(GameObject otherObject) {
    return (
        spot.getX() < otherObject.getSpot().getX() + otherObject.getSize().getWidth() && // droite
        spot.getX() + size.getWidth() > otherObject.getSpot().getX() && // gauche
        spot.getY() < otherObject.getSpot().getY() + otherObject.getSize().getHeight() && // bas
        spot.getY() + size.getHeight() > otherObject.getSpot().getY() // haut
    );
}

  public static void clearGameObjects() {
    gameObjects.clear();
  }

  // GETTERS

  @Override public Spot getSpot() { return spot; }
  @Override public Size getSize() { return size; }
  @Override public Color getColor() { return color; }
  public void setColor(Color color) {this.color = color;}
  
  public Spot getCoreSpot() { return coreSpot; }

}
