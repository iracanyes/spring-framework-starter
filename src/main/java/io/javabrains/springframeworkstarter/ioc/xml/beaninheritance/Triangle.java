package io.javabrains.springframeworkstarter.ioc.xml.beaninheritance;

import java.util.ArrayList;
import java.util.List;

public class Triangle {
  public static class Point{
    private int x;
    private int y;

    public int getY() {
      return y;
    }

    public void setY(int y) {
      this.y = y;
    }

    public int getX() {
      return x;
    }

    public void setX(int x) {
      this.x = x;
    }
  }

  private List<Point> points = new ArrayList<>();

  public List<Point> getPoints() {
    return points;
  }

  public void setPoints(List<Point> points) {
    this.points = points;
  }
}
