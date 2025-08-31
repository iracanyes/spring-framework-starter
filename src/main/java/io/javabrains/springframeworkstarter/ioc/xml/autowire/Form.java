package io.javabrains.springframeworkstarter.ioc.xml.autowire;

public class Form {
  private Rectangle rectangle;
  private Triangle triangle;

  public Rectangle getRectangle() {
    return rectangle;
  }

  public void setRectangle(Rectangle rectangle) {
    this.rectangle = rectangle;
  }

  public Triangle getTriangle() {
    return triangle;
  }

  public void setTriangle(Triangle triangle) {
    this.triangle = triangle;
  }
}
