package org.openjfx.model.gameobject;

import org.openjfx.model.Audio;
import org.openjfx.model.Game;
import org.openjfx.model.util.Segment;
import org.openjfx.model.util.Size;
import org.openjfx.model.util.Spot;
import org.openjfx.view.OvalView;

import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.Random;

public class Ball extends GameObject {

  private static ArrayList<Ball> balls= new ArrayList<>();  //liste de toute les balles
  private int velocity = 4; // vitesse en pixel par frame
  private double angle;
  private static int piercing = 0; // nombre de briques que la balle peut percer sans changer de trajectoire. Par défaut, la balle ne perce par les briques
  private int piercingCharge = 0; // nombre de charge de percée restante (diminue de 1 à chaque percée). Réafécté à piercing quand la balle touche la raquette

  private static final int priorSpotsThreshold = 20;
  private ArrayList<Spot> priorSpots; // liste contenant les (posMaxTrail) positions précédentes de la balle
  private Color trailColor;

  private Spot lastCoreSpot; // dernière position de la balle (permet de séparer la logique de trainée de la balle de la logique de collision)
  private boolean ignoreNextCollision; // sans cela la balle resterait bloquée à la surface de la raquette

	public Ball(Spot spot, Size size) {
    super(spot, size);
    priorSpots = new ArrayList <Spot>();
    lastCoreSpot = coreSpot;
    balls.add(this);   //ajout de la balle a la liste de toute les balles
    this.angle = Math.toRadians(randomStart()); // angle de la balle en radian

    // Couleur de trainée aléatoire
    trailColor = new Color(Math.random(), Math.random(), Math.random(), 1.0);
  }

  public Ball(Spot spot, Size size, double angle) {
    this(spot, size);
    this.angle = angle; // angle de la balle en radian
  }

  public int randomStart(){
    Random rn = new Random();
    int result;
    int whichInterval = rn.nextInt(2); //0 pour le premier et 1 pour le deuxieme
    if(whichInterval == 0){
      result = rn.nextInt(-105 + 136) - 135;   //  [-135 ; -105] soit de 105 à 135 degrés
    }else {
      result = rn.nextInt(-45 + 76) - 75;   //   [-75 ; -45]  soit de 45 à 75 degrés
    }
    return result;
  }

  public static void update() {

    for (int i = 0; i < balls.size(); i++) { // parcours la liste des balles

      Ball ball = balls.get(i);   //recupere la balle d'indice i dans la liste

      if (ball.spot.getX() <= 0 || ball.spot.getX() >= Game.width - ball.size.getWidth()) { // collision avec les bords droite et gauche de la fenêtre
        ball.angle = Math.PI - ball.angle;
      }

      if (ball.spot.getY() <= 0) { // collision avec le haut de la fenêtre
        ball.angle = -ball.angle;
      }

      if (ball.spot.getY() >= Game.height){  //si la balle touche le bas de la fenetre elle est suprimée
        gameObjects.remove(ball);
        balls.remove(i);
      }

      ball.move();
      Segment trajectorySegment = new Segment(ball.lastCoreSpot.getX(), ball.lastCoreSpot.getY(), ball.coreSpot.getX(), ball.coreSpot.getY());

      // Test la collision avec les briques
      for (Brick brick : Brick.getBricks()) {
        if (brick.isAlive() && ball.collide(brick)) { // TEST DE PROXIMITÉ MANQUANT POUR L'OPTIMISATION

          // Tests de collision avancé. Le test pour la collision avec le bas est en premier car elle est plus fréquente
          if (trajectorySegment.intersect(brick.getSegBottom()) || trajectorySegment.intersect(brick.getSegTop())) { // haut et bas
            brick.destroy();
            if (ball.piercingCharge > 0) {
              ball.piercingCharge--;
            } else {
              ball.angle = -ball.angle;
            }
            Game.increaseScore();
            Audio.playBounceSound();
            break;
          }

          if (trajectorySegment.intersect(brick.getSegLeft()) || trajectorySegment.intersect(brick.getSegRight())) { // gauche et droite
            brick.destroy();
            if (ball.piercingCharge > 0) {
              ball.piercingCharge--;
            } else {
              ball.angle = Math.PI - ball.angle;
            }
            Game.increaseScore();
            Audio.playBounceSound();
            break;
          }

        }
      }

      // Test de collision avec la raquette
      if (!ball.ignoreNextCollision) {
        if (trajectorySegment.intersect(Game.paddle.getSegTop()) || trajectorySegment.intersect(Game.paddle.getSegBottom())) { // haut et bas
          ball.angle = -ball.angle;
          ball.ignoreNextCollision = true;
          ball.piercingCharge = piercing;
        }
        if (trajectorySegment.intersect(Game.paddle.getSegLeft()) || trajectorySegment.intersect(Game.paddle.getSegRight())) { // gauche et droite
          ball.angle = Math.PI - ball.angle;
          ball.ignoreNextCollision = true;
          ball.piercingCharge = piercing;
        }
      } else { 
        ball.ignoreNextCollision = false;
      }

    }
    if(balls.size() == 0){    //si le nombre de balle atteind 0 alors defaite
      Game.defeat();
    }
  }

  @Override
  public void render() {
    DrawTrail();
    new OvalView().render(this);
  }

  public void DrawTrail() {
    double opacity = 1.0;
    for (int i = 0; i < priorSpots.size(); i++) {
      new OvalView().render(new Trail(
        priorSpots.get(i),
        size,
        new Color(trailColor.getRed(), trailColor.getGreen(), trailColor.getBlue(), opacity)
      ));
      opacity = Math.max(opacity - 1.0 / priorSpotsThreshold, 0);
    }
  }

  class Trail implements GameObjectModel { // classe interne représentant un fragment de la trainée de la balle

    private Spot spot;
    private Size size;
    private Color color;

    Trail(Spot spot, Size size, Color color) {
      this.spot = spot;
      this.size = size;
      this.color = color;
    }

    public Spot getSpot() { return spot; }
    public Size getSize() { return size; }
    public Color getColor() { return color; }

  }

  // Bouge la balle en direction de son angle de velocity pixels
  public void move() {

    int currentSpeed = /* Game.getSpeed() */ + velocity; // `Game.speed` augmente avec le score
    lastCoreSpot = new Spot(coreSpot.getX(), coreSpot.getY()); // met à jour la position précédente de la balle
    priorSpots.add(0, new Spot(spot.getX(), spot.getY())); // ajoute la position actuelle au tableau des positions précédentes de la balle
    if (priorSpots.size() > priorSpotsThreshold) { // ne conserve que les priorSpotsThreshold positions précédentes de la balle
      priorSpots.remove(priorSpots.size() - 1);
    }

    spot.setSpot( // bouge la balle selon son angle et sa vélocité
      spot.getX() + currentSpeed * Math.cos(angle),
      spot.getY() + currentSpeed * Math.sin(angle)
    );
    updateCoreSpot();
    
  }

  public static void clearBalls() {
    balls.clear();
  }
  
  
  // GETTERS

  public static ArrayList<Ball> getBalls() { return balls; }
  public double getAngle() { return angle; }
  public static int getPiercing() { return piercing; }

  public static int getPriorSpotsThreshold() { return priorSpotsThreshold; }
  public ArrayList<Spot> getPriorSpots() { return priorSpots; }


  // SETTERS

  public static void setPiercing(int piercing) { Ball.piercing = piercing; }

}
