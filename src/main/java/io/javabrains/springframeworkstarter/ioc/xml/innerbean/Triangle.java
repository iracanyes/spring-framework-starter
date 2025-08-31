package io.javabrains.springframeworkstarter.ioc.xml.innerbean;

public class Triangle {
  public static class Point {
    private final int x;
    private final int y;

    public Point(int x,int y){
      this.x = x;
      this.y = y;
    }

    public int getX() {
      return x;
    }

    public int getY() {
      return y;
    }

    @Override
    public String toString() {
      return "Point{" +
        "x=" + x +
        ", y=" + y +
        '}';
    }
  }

  private String type;

  private Point point1;
  private Point point2;
  private Point point3;



  public Triangle(){
    this.type = "triangle";
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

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

  public void draw(){
    System.out.println("draw a triangle:\n" + this);
  }

  @Override
  public String toString() {
    return "Triangle{" +
      "type='" + type + '\'' +
      ", point1=" + point1 +
      ", point2=" + point2 +
      ", point3=" + point3 +
      '}';
  }
}
