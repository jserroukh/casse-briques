package org.openjfx.view;

import javafx.scene.canvas.GraphicsContext;

public abstract class GameObjectView implements GameObjectRenderable {

  protected static Display display;
  protected static GraphicsContext graphicsContext;

  public static void setDisplay(Display display) {
    GameObjectView.display = display;
    GameObjectView.graphicsContext = display.getGraphicsContext();
  }

}
