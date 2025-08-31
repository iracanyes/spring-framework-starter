package io.javabrains.springframeworkstarter.ioc.annotations.autowired;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Triangle {
  private Point pointA;
  private Point pointB;
  private Point pointC;

  public Triangle(){}

  public Point getPointA() {
    return pointA;
  }

  @Autowired
  @Qualifier("")
  public void setPointA(Point pointA) {
    this.pointA = pointA;
  }

  public Point getPointB() {
    return pointB;
  }


  public void setPointB(Point pointB) {
    this.pointB = pointB;
  }

  public Point getPointC() {
    return pointC;
  }


  public void setPointC(Point pointC) {
    this.pointC = pointC;
  }
}
