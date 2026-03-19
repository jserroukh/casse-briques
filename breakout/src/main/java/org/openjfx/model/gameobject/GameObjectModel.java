package org.openjfx.model.gameobject;

import org.openjfx.model.util.Size;
import org.openjfx.model.util.Spot;

import javafx.scene.paint.Color;

public interface GameObjectModel {
  
  Spot getSpot();
  Size getSize();
  Color getColor();

}
