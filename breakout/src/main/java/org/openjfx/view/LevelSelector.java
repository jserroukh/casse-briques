package org.openjfx.view;

import org.openjfx.model.Game;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class LevelSelector extends StackPane { // volet servant de sélecteur de niveaux

  public LevelSelector(StackPane rootPane) {

    setVisible(false); // ce volet est invisible par défaut
    setPadding(new Insets(150));
    rootPane.getChildren().add(this); // ajout de ce volet au volet principal

    VBox levelSelectorBox = new VBox();
    levelSelectorBox.setAlignment(javafx.geometry.Pos.TOP_CENTER);
    levelSelectorBox.setBackground(new Background(new BackgroundFill(
      Color.GRAY, // Background color
      CornerRadii.EMPTY, // No rounded corners
      null // No insets
    )));
    levelSelectorBox.setPadding(new Insets(20));
    levelSelectorBox.getStyleClass().add("level-selector-pane");
    getChildren().add(levelSelectorBox);

    Label headingLabel = new Label("Choisissez un niveau :");
    headingLabel.getStyleClass().add("level-selector-pane__heading");
    levelSelectorBox.getChildren().add(headingLabel);
    
    GridPane levelButtonGrid = new GridPane(10, 10);
    for (int i = 0; i < Game.getNbLevel() / 4; i++) { // fait en sorte que chaque colonne prenne 20% de la largeur disponible
      ColumnConstraints cc = new ColumnConstraints();
      cc.setPercentWidth(20);
      levelButtonGrid.getColumnConstraints().add(cc);
    }
    levelSelectorBox.getChildren().add(levelButtonGrid);

    for (int i = 0; i < 20; i++) {
      final int buttonNumber = i + 1;
      Button button = new Button("LVL " + (i + 1));
      button.setPrefWidth(Double.MAX_VALUE);
      button.setFocusTraversable(false);
      button.setOnAction(e -> {
        Game.setLevel(buttonNumber);
        Game.reset();
        togglePane();
      });
      levelButtonGrid.add(button, i % 5, i / 5);
    }

  }
 
  public void togglePane() { // Rend le volet visible et pause la boucle de jeu (et inversement)
    Game.toggleMainTimeline();
    setVisible(!isVisible());
  }

}
