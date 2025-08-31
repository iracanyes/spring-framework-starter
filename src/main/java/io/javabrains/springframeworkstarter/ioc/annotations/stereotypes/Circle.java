/**
 *
 * The spring stereotype annotation {@code @Component} marks a class as bean
 * so you don't have to declare it inside your application context xml
 * If component (bean) name isn't provided, the bean name will default to the class name (lowercase).
 *
 * !!Important!!: Using annotation to declare bean has its limitation, you can only declare one bean for each class.
 * If a bean is used multiple time with different properties or constructor arguments, you will need to declare them
 * inside your application context XML
 *
 *
 * Marking a class with the spring stereotype annotation {@code @Component} is same as application context XML configuration:
 * {@code <bean id="circle" class="io.javabrains.springframeworkstarter.ioc.annotations.stereotypes.Circle" />}
 */
package io.javabrains.springframeworkstarter.ioc.annotations.stereotypes;

import io.javabrains.springframeworkstarter.common.Point;
import io.javabrains.springframeworkstarter.common.Shape;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

@Component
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
