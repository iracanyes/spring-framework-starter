package io.javabrains.springframeworkstarter.ioc.xml.objectinjection;

public class Triangle {
  private final Point a;
  private final Point b;
  private final Point c;

  public Triangle(Point a, Point b, Point c) {
    this.a = a;
    this.b = b;
    this.c = c;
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

  public void draw() {
    System.out.println(a);
    System.out.println(b);
    System.out.println(c);
  }
}
