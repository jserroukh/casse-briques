package org.openjfx.view;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import org.openjfx.model.Game;
import org.openjfx.model.Boutique;

import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class HomeScreen {

    private Stage stage;
    private Scene scene;
    private VBox layout;
    private Button startButton; // Bouton pour démarrer le jeu

    public HomeScreen(Stage stage) {
        this.stage = stage;

        // Utiliser les dimensions du jeu pour la taille de la fenêtre
        layout = new VBox(20); // Layout vertical avec espacement
        layout.setAlignment(Pos.CENTER); // Centrer les éléments

        // Définir la taille de la scène avec les dimensions du jeu
        scene = new Scene(layout, Game.width, Game.height); // Taille dynamique
        stage.setScene(scene);
        stage.setTitle("Menu Principal");

        // Charger le fichier CSS
        String css = getClass().getResource("/org/openjfx/styles/homeScreen.css").toExternalForm();
        scene.getStylesheets().add(css);

        // Charger l'icône de la fenêtre
        Image image = new Image(getClass().getResource("/org/openjfx/logo/icon.jpg").toExternalForm());
        stage.getIcons().add(image);

        // Créer les boutons
        createButtons();

        stage.show();
    }

    private void createButtons() {
        startButton = new Button("Démarrer le Jeu");
        Button shop = new Button("Shop");
        Button helpButton = new Button("Aide");
        Button exitButton = new Button("Quitter");

        // Appliquer des classes CSS aux boutons pour le style
        startButton.getStyleClass().add("button");
        shop.getStyleClass().add("button");
        helpButton.getStyleClass().add("button");
        exitButton.getStyleClass().add("button");

        // Définir les actions des boutons
        startButton.setOnAction(e -> gameStart());
        shop.setOnAction(e -> showBoutiqueInfo());
        helpButton.setOnAction(e -> showHelp());
        exitButton.setOnAction(e -> exitGame());

        // Ajouter les boutons au layout
        layout.getChildren().addAll(new Text("Bienvenue dans Breakout!"), startButton, shop, helpButton, exitButton);
    }

    private void gameStart() {
        Game.startGame(stage);
    }

    private void showBoutiqueInfo() {
        Stage infoStage = new Stage();
        infoStage.initModality(Modality.APPLICATION_MODAL); // Empêcher l'interaction avec la fenêtre principale
        infoStage.setTitle("Informations sur la boutique");
    
        VBox infoLayout = new VBox(10);
        infoLayout.setPadding(new Insets(20));
        infoLayout.setAlignment(Pos.CENTER);
    
        Text infoText = new Text("Couleur Paddle disponibles dans la boutique.");
        infoText.setFont(new javafx.scene.text.Font(14)); // Taille de la police
        infoText.setFill(Color.WHITE); // Couleur du texte
        infoLayout.getChildren().add(infoText);
        Text infoText2 = new Text("B en jeux pour la Boutique");
        infoText.setFont(new javafx.scene.text.Font(14)); // Taille de la police
        infoText.setFill(Color.WHITE); // Couleur du texte
        infoLayout.getChildren().add(infoText2);
    
        // Afficher les couleurs disponibles et leurs prix
        Color[] couleursDisponibles = Boutique.getCouleursDisponibles();
        int[] prixCouleurs = Boutique.getPrixCouleurs();
    
        for (int i = 0; i < couleursDisponibles.length; i++) {
            HBox hbox = new HBox(10);
            hbox.setAlignment(Pos.CENTER);
    
            // Afficher la couleur
            Rectangle couleurRect = new Rectangle(50, 50);
            couleurRect.setFill(couleursDisponibles[i]);
    
            // Afficher le prix
            Text prixText = new Text("Prix : " + prixCouleurs[i] + " Gold");
            prixText.setFill(Color.WHITE); // Couleur du texte
    
            hbox.getChildren().addAll(couleurRect, prixText);
            infoLayout.getChildren().add(hbox);
        }
    
        // Bouton pour fermer la fenêtre
        Button fermerButton = new Button("Fermer");
        fermerButton.setOnAction(e -> infoStage.close());
        infoLayout.getChildren().add(fermerButton);
    
        infoLayout.setStyle("-fx-background-color: #333333;"); // Fond sombre
        Scene infoScene = new Scene(infoLayout, 300, 400);
        infoStage.setScene(infoScene);
        infoStage.show();
    }

    private void showHelp() {
        System.out.println("A LAIDE");
    }

    private void exitGame() {
        stage.close(); // Fermer l'application
    }

    public Scene getScene() {
        return scene; // Retourner la scène
    }
}