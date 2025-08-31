package io.javabrains.springframeworkstarter.ioc.interfaceorientedprogramming;

import java.util.ArrayList;
import java.util.List;

public class Triangle implements Shape {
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

    @Override
    public String toString() {
      return "Point{" +
        "x=" + x +
        ", y=" + y +
        '}';
    }
  }

  private List<Point> points = new ArrayList<>(3);

  public List<Point> getPoints() {
    return points;
  }

  public void setPoints(List<Point> points) {
    System.out.println("Set points using context");
    this.points = points;
  }

  @Override
  public void draw(){
    System.out.println("Drawing points of the triangle...");
    for(Point point:points){
      System.out.println(point);
    }
  }

  @Override
  public String toString() {
    return "Triangle{" +
      "points=" + points +
      '}';
  }
}

