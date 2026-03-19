package org.openjfx.model.util;

public class Segment {
    
  double x1, y1;
  double x2, y2;

  public Segment(double x1, double y1, double x2, double y2) {
    this.x1 = x1;
    this.y1 = y1;
    this.x2 = x2;
    this.y2 = y2;
  }

  private double vectorProduct(double ax, double ay, double bx, double by){
    return ax * by - ay * bx;
  }
  
  public boolean intersect(Segment otherSegment) {

    double dx1 = this.x2 - this.x1;
    double dy1 = this.y2 - this.y1;
    double dx2 = otherSegment.x2 - otherSegment.x1;
    double dy2 = otherSegment.y2 - otherSegment.y1;

    double dx = otherSegment.x1 - this.x1;
    double dy = otherSegment.y1 - this.y1;

    double det = vectorProduct(dx1, dy1, dx2, dy2);
    
    if (det == 0) {
      return overlap(otherSegment);
    }

    double t = vectorProduct(dx, dy, dx2, dy2) / det;
    double u = vectorProduct(dx, dy, dx1, dy1) / det;

    return (t >= 0 && t <= 1 && u >= 0 && u <= 1);

  }

  private boolean overlap(Segment seg1) {
    return (
      Math.max(this.x1, this.x2) >= Math.min(seg1.x1, seg1.x2) &&
      Math.min(this.x1, this.x2) <= Math.max(seg1.x1, seg1.x2) &&
      Math.max(this.y1, this.y2) >= Math.min(seg1.y1, seg1.y2) &&
      Math.min(this.y1, this.y2) <= Math.max(seg1.y1, seg1.y2)
    );
  }

}
