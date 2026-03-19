package org.openjfx.model.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.openjfx.model.util.Size;

public class SizeTest {
  
  @Test
  void When_SettingWidth_Expect_SizeWidthMatchGivenWidth() {
    Size size = new Size();
    int width = 100;
    size.setWidth(width);
    assertEquals(size.getWidth(), width);
  }

  @Test
  void When_SettingHeight_Expect_SizeHeightMatchGivenHeight() {
    Size size = new Size();
    int height = 50;
    size.setHeight(height);
    assertEquals(size.getHeight(), height);
  }

}
