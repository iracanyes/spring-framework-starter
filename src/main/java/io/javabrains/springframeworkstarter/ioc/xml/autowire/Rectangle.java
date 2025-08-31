package io.javabrains.springframeworkstarter.ioc.xml.autowire;

public class Rectangle {
  public static class Point {
    private int x;
    private int y;
    public Point(int x, int y) {
      this.x = x;
    }

    public int getX() {
      return x;
    }

    public int getY() {
      return y;
    }
  }
  private Point point1;
  private Point point2;
  private Point point3;
  private Point point4;

  public Point getPoint1() {
    return point1;
  }

  public void setPoint1(Point point1) {
    this.point1 = point1;
  }

  public Point getPoint2() {
    return point2;
  }

  public void setPoint2(Point point2) {
    this.point2 = point2;
  }

  public Point getPoint3() {
    return point3;
  }

  public void setPoint3(Point point3) {
    this.point3 = point3;
  }

  public Point getPoint4() {
    return point4;
  }

  public void setPoint4(Point point4) {
    this.point4 = point4;
  }
}
