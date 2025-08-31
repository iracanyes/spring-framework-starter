/**
 *
 */
package io.javabrains.springframeworkstarter.ioc.annotations.jsr250;

import io.javabrains.springframeworkstarter.common.Point;
import io.javabrains.springframeworkstarter.common.Shape;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;


public class Circle implements Shape {
  private Point center;
  private double radius;

  public Point getCenter() {
    return center;
  }

  /**
   * {@code @Resource} will looks for a bean id, name or alias equal to the property name.
   * @param center
   */
  @Resource(name = "center-jsr-250")
  public void setCenter(Point center) {
    this.center = center;
  }

  public double getRadius() {
    return radius;
  }

  public void setRadius(double radius) {
    this.radius = radius;
  }

  @Override
  public void draw() {
    System.out.println("Drawing Circle ... ");
    System.out.println("Circle: center point is - " + center);
    System.out.println("Circle: radius is - " + radius);
  }

  @PostConstruct
  public void initialize(){
    System.out.println("Initializing Circle ... ");
  }

  @PreDestroy
  public void destroy(){
    System.out.println("Destroying Circle ... ");
  }
}
