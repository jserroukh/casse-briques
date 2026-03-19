package org.openjfx.view;

import org.openjfx.controller.KeyHandler;
import org.openjfx.controller.MouseHandler;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

import org.openjfx.model.Boutique;
import org.openjfx.model.Currency;
import org.openjfx.model.Game;

public class Display {

  private Stage stage;
  private Scene scene;
  private StackPane rootPane;
  private Canvas canvas;
  private GraphicsContext graphicsContext;

  private LevelSelector levelSelector;

  private KeyHandler keyHandler;
  private MouseHandler mouseHandler;

  private int canvasWidth = 1000;
  private int canvasHeight = 1000;
  private double gameXGap; // décallage du casse-briques (1000 par 1000) par rapport au bord gauche de l'écran. Il est de 0 en mode fenêtré.
  private double gameYGap;
  private Currency currency;
  private static Display instance;
  
  public Display(Stage stage) {

    this.stage = stage;
    canvas = new Canvas(canvasWidth, canvasHeight);
    graphicsContext = canvas.getGraphicsContext2D();
    GameObjectView.setDisplay(this);

    rootPane = new StackPane(canvas);
    rootPane.getStyleClass().add("root-pane");
    scene = new Scene(rootPane);
    
    
    Image image = new Image(getClass().getResource("/org/openjfx/logo/icon.jpg").toExternalForm()); // chargement de l'image du logo
    stage.getIcons().add(image); // ajout du logo à la fenêtre
    
    stage.setFullScreenExitHint(""); // désactive le "Appuyer sur Echap pour sortir du mode Plein écran"
    stage.setTitle("Breakout");
    stage.setScene(scene);
    stage.show();

    levelSelector = new LevelSelector(rootPane);

    // Met en place l'écoute des évenements clavier/souris
    keyHandler = new KeyHandler(this);
    mouseHandler = new MouseHandler(this);

    gameXGap = 0;
    gameYGap = 0;

    currency = new Currency(0);//solde de base

  }

  public void toggleFullScreen() { // bascule entre plein écran et fenêtré

    stage.setFullScreen(!stage.isFullScreen());

    if (stage.isFullScreen()) {
      gameXGap = (scene.getWidth() - 1000) / 2;
      gameYGap = Math.max(0, (scene.getHeight() - 1000) / 2);
    } else {
      gameXGap = 0;
      gameYGap = 0;
    }

  }

  public void renderBackground() {
    graphicsContext.setFill(Color.BLACK);
    graphicsContext.fillRect(0, 0, canvasWidth, canvasHeight);
  }

  public void renderCurrency() {
    graphicsContext.setFill(Color.web("#FFD700")); // Couleur dorée
    graphicsContext.setFont(new javafx.scene.text.Font("Arial", 24)); // Change la police et la taille
    graphicsContext.fillText("Gold: " + currency.getAmount(), 80, 30); // Affiche la monnaie en haut à gauche
  }

  public void openBoutique() {
    // Mettre le jeu en pause
    Game.togglePause();

    Stage boutiqueStage = new Stage();
    boutiqueStage.initModality(Modality.APPLICATION_MODAL); // Empêcher l'interaction avec le jeu
    boutiqueStage.setTitle("Boutique");

    VBox boutiqueLayout = new VBox(10);
    boutiqueLayout.setPadding(new Insets(20));
    boutiqueLayout.setAlignment(Pos.CENTER);

    // Afficher le montant de Gold disponible
    Text goldText = new Text("Gold disponible : " + Game.getCurrency().getAmount());
    goldText.setFill(Color.web("#FFD700")); // Couleur dorée
    goldText.setFont(new javafx.scene.text.Font(16)); // Taille de la police
    boutiqueLayout.getChildren().add(goldText);

    Color[] couleursDisponibles = Boutique.getCouleursDisponibles();
    int[] prixCouleurs = Boutique.getPrixCouleurs();

    for (int i = 0; i < couleursDisponibles.length; i++) {
        HBox hbox = new HBox(10);
        hbox.setAlignment(Pos.CENTER);

        Rectangle couleurRect = new Rectangle(50, 50);
        couleurRect.setFill(couleursDisponibles[i]);

        Text prixText = new Text("Prix : " + prixCouleurs[i] + " Gold");

        Button acheterButton = new Button("Acheter");
        final int index = i; // Copie locale et finale de i
        acheterButton.setOnAction(e -> {
            if (Boutique.acheterCouleur(index, Game.getCurrency())) {
                // Mettre à jour le montant de Gold affiché
                goldText.setText("Gold disponible : " + Game.getCurrency().getAmount());
                System.out.println("Couleur achetée : " + couleursDisponibles[index]);
                boutiqueStage.close(); // Fermer la boutique après l'achat
            } else {
                System.out.println("Pas assez de Gold pour acheter cette couleur.");
            }
        });

        hbox.getChildren().addAll(couleurRect, prixText, acheterButton);
        boutiqueLayout.getChildren().add(hbox);
    }

    Button fermerBoutiqueButton = new Button("Fermer");
    fermerBoutiqueButton.setOnAction(e -> {
        boutiqueStage.close(); // Fermer la boutique
        Game.togglePause(); // Reprendre le jeu
    });
    boutiqueLayout.getChildren().add(fermerBoutiqueButton);

    Scene boutiqueScene = new Scene(boutiqueLayout, 300, 400);
    boutiqueStage.setScene(boutiqueScene);

    // Lorsque la boutique est fermée, reprendre le jeu
    boutiqueStage.setOnHidden(e -> Game.togglePause());

    boutiqueStage.show();
}


  // GETTERS
  public static Display getInstance(Stage stage) {
    if (instance == null) {
        instance = new Display(stage);
    }
    return instance;
  }
  public Currency getCurrency() {
    return currency; // Assurez-vous que currency est bien initialisé
 }
  public Stage getStage() { return stage; }
  public Scene getScene() { return scene; }
  public GraphicsContext getGraphicsContext() { return graphicsContext; }
  public LevelSelector getLevelSelector() { return levelSelector; }
  public double getGameXGap() { return gameXGap; }

}
