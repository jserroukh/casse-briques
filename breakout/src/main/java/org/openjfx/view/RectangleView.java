package org.openjfx.view;

import org.openjfx.model.gameobject.GameObjectModel;

public class RectangleView extends GameObjectView {

  @Override
  public void render(GameObjectModel model) {
    
    graphicsContext.setFill(model.getColor());
    graphicsContext.fillRect(
      model.getSpot().getX(),
      model.getSpot().getY(),
      model.getSize().getWidth(),
      model.getSize().getHeight()
    );

  }
  
}
