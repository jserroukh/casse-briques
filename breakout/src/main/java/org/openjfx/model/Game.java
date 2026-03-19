package org.openjfx.model;

import java.util.function.BooleanSupplier;

import org.openjfx.model.gameobject.Ball;
import org.openjfx.model.gameobject.Bonus;
import org.openjfx.model.gameobject.Brick;
import org.openjfx.model.gameobject.GameObject;
import org.openjfx.model.gameobject.Paddle;
import org.openjfx.model.util.Size;
import org.openjfx.model.util.Spot;
import org.openjfx.view.Display;
import org.openjfx.view.HomeScreen;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Game extends Application {

    public static final int width = 1000; // Dimensions fenêtre du jeu
    public static final int height = 1000; // Dimensions fenêtre du jeu
    private static boolean gameStarted = false;
    private static int score = 0;
    private static int record = 0;
    private static int speed = 0; // Système d'accélération du jeu au cours du temps (balle, briques descendantes, etc.)

    public static Paddle paddle;
    private static Ball ball;
    private static Currency currency = new Currency(0);

    private Display display;
    private static Timeline mainTimeline;
    private static int nbLevel = 20; // Nombre de niveaux du jeu
    private static int level = 2; // Niveau actuel

    @Override
    public void start(Stage stage) throws Exception {
        // Afficher l'écran d'accueil en premier
        HomeScreen homeScreen = new HomeScreen(stage);
        stage.setScene(homeScreen.getScene());
        stage.show();
    }

    public static void startGame(Stage stage) {
        // Initialiser le jeu
        Display display = new Display(stage);
        stage.setScene(display.getScene());

        // Initialise la timeline du jeu
        mainTimeline = new Timeline(new KeyFrame(Duration.millis(16.667), e -> run(display.getGraphicsContext())));
        mainTimeline.setCycleCount(Timeline.INDEFINITE);

        // Initialiser les objets du jeu
        Brick.initializeBricks(level);
        paddle = new Paddle(new Spot(width / 2 - 100, height * 0.9), new Size(200, 40));
        ball = new Ball(new Spot(500, 800), new Size(16, 16));

        // Démarrer la timeline
        mainTimeline.play();

        // Jouer la musique du jeu
        Audio.setUpSound();
        Audio.playMainThemeSong();
    }

    private static void run(GraphicsContext gc) { // Méthode de jeu appelée à chaque tick (probablement 60 fois par seconde)
        // Rendre le fond du jeu
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, width, height);

        // Afficher le score et le record
        gc.setFill(Color.WHITE);
        gc.setFont(Font .font(25));
        gc.fillText("Score: " + score, 100, 800);
        gc.fillText("Record: " + record, width - 150, 800);
        gc.fillText("Volume: " + (int)(Audio.getVolume() * 100) + "%", 100, 750);
        gc.setFill(Color.web("#FFD700")); // Couleur dorée
        gc.setFont(Font.font(25)); // Police et taille du texte
        gc.fillText("Gold: " + (Game.getCurrency().getAmount()), 100, 850); // Afficher la monnaie

        
        if (gameStarted) {
            Ball.update();
            Bonus.updateAllBonuses();
        } else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Click to Start", width / 2, 750);
        }
        
        GameObject.renderAll();
    }

    public static void defeat() {
        if (score >= record) {
            record = score;
        }
        Audio.playLoosSound();  // Joue le son de défaite
        gameStarted = false;
        score = 0;
        speed = 0;
        reset();
    }

    public static void increaseScore() {
        score += 10;
        if (score % 50 == 0) { // Augmenter la vitesse tous les 50 points
            speed++;
        }
    }

    public static void toggleMainTimeline() {
        if (mainTimeline.getStatus() == Timeline.Status.RUNNING) {
            mainTimeline.pause();
        } else {
            mainTimeline.play();
        }
    }

    public static void reset() {
        GameObject.clearGameObjects();
        Ball.clearBalls();
        paddle = new Paddle(new Spot(width / 2 - 100, height * 0.9), new Size(200, 40));
        ball = new Ball(new Spot(500, 800), new Size(16, 16));
        Brick.initializeBricks(level);
    }

    public static void nextLevel() {
        level = Math.min(level + 1, nbLevel);
        reset();
    }

    // MAIN
    public static void main(String[] args) {
        launch(args); // Appelle la fonction start
    }

    public static Currency getCurrency() { 
        return currency;
    }

    public static void togglePause() {
        if (mainTimeline.getStatus() == Timeline.Status.RUNNING) {
            mainTimeline.pause();
        } else {
            mainTimeline.play();
        }
    }

    // GETTERS
    public static int getSpeed() { return speed; }
    public static Paddle getPaddle() { return paddle; }
    public static int getNbLevel() { return nbLevel; }
    
    public static int getScore() { return score; } 
    public static boolean isGameStarted() { return gameStarted; }

    // SETTERS
    public static void setLevel(int level) { Game.level = level; }
    public static void setGameStarted(boolean gameStarted) { Game.gameStarted = gameStarted; }
}
