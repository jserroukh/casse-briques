package org.openjfx.model.util;

public class Spot {

  private double x;
  private double y;

  public Spot() {
    this.x = 0;
    this.y = 0;
  }

  public Spot(double x, double y) { 
    this.x = x;
    this.y = y;
  }

  public Spot(int x, int y) {
    this.x = x;
    this.y = y;
  }

  public double getX() {
    return x;
  }

  public int getIntX() {
    return (int) x;
  }

  public void setX(double x) {
    this.x = x;
  }

  public void setX(int x) {
    this.x = x;
  }

  public double getY() {
    return y;
  }

  public int getIntY() {
    return (int) y;
  }

  public void setY(double y) {
    this.y = y;
  }

  public void setY(int y) {
    this.y = y;
  }

  public void setSpot(double x, double y){ 
    this.x = x;
    this.y = y;
  }

  public void setSpot(int x, int y) {
    this.x = x;
    this.y = y;
  }

}
