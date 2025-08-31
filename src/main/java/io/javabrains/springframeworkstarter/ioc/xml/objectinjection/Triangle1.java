package io.javabrains.springframeworkstarter.ioc.xml.objectinjection;

public class Triangle1 {
  private String type;
  private Point a;
  private Point b;
  private Point c;

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public Point getA() {
    return a;
  }

  public Point getB() {
    return b;
  }

  public Point getC() {
    return c;
  }

  public void setA(Point a) {
    this.a = a;
  }

  public void setB(Point b) {
    this.b = b;
  }

  public void setC(Point c) {
    this.c = c;
  }

  public void draw() {
    System.out.println("Bean ID: " + type);
    System.out.println(a);
    System.out.println(b);
    System.out.println(c);
  }


}
