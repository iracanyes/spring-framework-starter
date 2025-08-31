/**
 * Spring container will use the setter method mark with {@code @Autowired} annotation
 * to inject a bean of type "io.javabrains.springframeworkstarter.ioc.annotations.autowired.Point"
 */
package io.javabrains.springframeworkstarter.ioc.annotations.autowired;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Circle implements Shape {
  private Point center;

  public Circle(Point center) {
    this.center = center;
  }

  @Override
  public void draw() {
    System.out.println("Drawing Circle ... ");
    System.out.println("Circle: center point is - " + center);
  }

  public Point getCenter() {
    return center;
  }

  /**
   * {@code @Autowired} annotation tell Spring to inject a bean of this type using the settter at initialization time
   * for required settings
   * @param center
   */
  @Autowired
  public void setCenter(Point center) {
    this.center = center;
  }
}
