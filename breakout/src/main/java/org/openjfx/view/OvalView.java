package org.openjfx.view;

import org.openjfx.model.gameobject.GameObjectModel;

public class OvalView extends GameObjectView {

  @Override
  public void render(GameObjectModel model) {
    
    graphicsContext.setFill(model.getColor());
    graphicsContext.fillOval(
      model.getSpot().getX(),
      model.getSpot().getY(),
      model.getSize().getWidth(),
      model.getSize().getHeight()
    );

  }
  
}
