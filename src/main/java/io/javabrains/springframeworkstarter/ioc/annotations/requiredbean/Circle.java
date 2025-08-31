/**
 * Required member variables must inject using constructor injection
 */
package io.javabrains.springframeworkstarter.ioc.annotations.requiredbean;

public class Circle implements Shape {
  private Point center;

  public Circle(Point center) {
    this.center = center;
  }

  @Override
  public void draw() {
    System.out.println("Drawing Circle ... ");
    System.out.println("Circle: center poit is - " + center);
  }

  public Point getCenter() {
    return center;
  }

  /**
   * {@code @Required} annotation is deprecated since 5.1, in favor of using constructor injection
   * for required settings
   * @param center
   */
  //@Required
  public void setCenter(Point center) {
    this.center = center;
  }
}
