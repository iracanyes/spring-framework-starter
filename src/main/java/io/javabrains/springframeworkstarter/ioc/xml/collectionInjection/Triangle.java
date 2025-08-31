/**
 * Spring IOC provides a way to inject collection using:
 *  - list tag
 *  - map tag
 *  - set tag
 */
package io.javabrains.springframeworkstarter.ioc.xml.collectionInjection;

import java.util.ArrayList;
import java.util.List;

public class Triangle {
  public static class Point{
    private int x;
    private int y;

    public int getX() {
      return x;
    }

    public void setX(int x) {
      this.x = x;
    }

    public int getY() {
      return y;
    }

    public void setY(int y) {
      this.y = y;
    }
  }

  private List<Point> points = new ArrayList<>();

  public Triangle(){}

  public Triangle(List<Point> points){
    this.points = points;
  }

  public List<Point> getPoints() {
    return points;
  }

  public void setPoints(List<Point> points) {
    this.points = points;
  }

  public void draw(){
    System.out.println("Drawing Triangle ...");
    for(Point p: points){
      System.out.println("Point[ x = " + p.getX() + ", y = " + p.getY() + " ]");
    }
  }
}
