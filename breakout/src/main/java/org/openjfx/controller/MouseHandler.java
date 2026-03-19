package org.openjfx.controller;

import org.openjfx.model.Game;
import org.openjfx.view.Display;

import javafx.scene.input.MouseEvent;

public class MouseHandler {

  private Display display;
  
  public MouseHandler(Display display) {
    this.display = display;
    display.getScene().setOnMouseClicked(e -> mouseClicked(e));
    display.getScene().setOnMouseMoved(e -> mouseMoved(e));
  }

  public void mouseClicked(MouseEvent e) {
    Game.setGameStarted(true);
  }

  public void mouseMoved(MouseEvent e) {
    Game.getPaddle().update(e.getX() - display.getGameXGap());
  }

}
