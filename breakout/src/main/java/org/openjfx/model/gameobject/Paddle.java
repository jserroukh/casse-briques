package org.openjfx.model.gameobject;

import javafx.scene.paint.Color;
import org.openjfx.model.util.Segment;
import org.openjfx.model.util.Size;
import org.openjfx.model.util.Spot;
import org.openjfx.view.RectangleView;

public class Paddle extends GameObject {

    private Segment segTop, segBottom, segLeft, segRight;
    private static Color couleur = Color.WHITE; // Couleur par défaut du paddle

    public Paddle(Spot spot, Size size) {
        super(spot, size);

        // Crée un segment par côté à partir de size et de spot
        segTop = new Segment(spot.getX(), spot.getY(), spot.getX() + size.getWidth(), spot.getY());
        segBottom = new Segment(spot.getX(), spot.getY() + size.getHeight(), spot.getX() + size.getWidth(), spot.getY() + size.getHeight());
        segLeft = new Segment(spot.getX(), spot.getY(), spot.getX(), spot.getY() + size.getHeight());
        segRight = new Segment(spot.getX() + size.getWidth(), spot.getY(), spot.getX() + size.getWidth(), spot.getY() + size.getHeight());
    }

    public Paddle(Size size) { // Initialise les positions du paddle à 0
        this(new Spot(0, 0), size);
    }

    public void update(double mouseX) {
        setCoreSpot(new Spot(
                (int) mouseX,
                coreSpot.getY() // Modifie verticalement en fonction de la souris
        ));
        // Mise à jour des positions du paddle
        segTop = new Segment(spot.getX(), spot.getY(), spot.getX() + size.getWidth(), spot.getY());
        segBottom = new Segment(spot.getX(), spot.getY() + size.getHeight(), spot.getX() + size.getWidth(), spot.getY() + size.getHeight());
        segLeft = new Segment(spot.getX(), spot.getY(), spot.getX(), spot.getY() + size.getHeight());
        segRight = new Segment(spot.getX() + size.getWidth(), spot.getY(), spot.getX() + size.getWidth(), spot.getY() + size.getHeight());
    }

    @Override
    public void render() {
        new RectangleView().render(this);
    }

    public Segment getSegTop() { return segTop; }
    public Segment getSegBottom() { return segBottom; }
    public Segment getSegLeft() { return segLeft; }
    public Segment getSegRight() { return segRight; }

    public void setCouleur(Color couleur) {
      this.couleur = couleur;
      setColor(couleur); // Mettre à jour la couleur dans le modèle
  }

    public static Color getCouleur() {
        return couleur;
    }
}