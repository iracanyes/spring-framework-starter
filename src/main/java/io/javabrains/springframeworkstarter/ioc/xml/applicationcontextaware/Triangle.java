/**
 * Spring provides few Aware interface which allow access to Spring container
 * - ApplicationContextAware: Provides access to the Application context
 * - BeanNameAware : Provides access to Bean names
 *
 * Here Spring will inject ApplicationContext using the setter method
 * BeanNameAware provide access to the Bean name of this class, now we can configure the bean name with the setter method
 * The nome provided using setBeanName will be used as the bean name
 */
package io.javabrains.springframeworkstarter.ioc.xml.applicationcontextaware;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

public class Triangle implements ApplicationContextAware, BeanNameAware {
  private static final Logger LOGGER = LoggerFactory.getLogger(Triangle.class.getSimpleName());
  private ApplicationContext context;
  private String beanName;



  public static class Point{
    private int x;
    private int y;

    public int getX() {
      return x;
    }

    public void setX(int x) {
      this.x = x;
    }

    public int getY() {
      return y;
    }

    public void setY(int y) {
      this.y = y;
    }

    @Override
    public String toString() {
      return "Point{" +
        "x=" + x +
        ", y=" + y +
        '}';
    }
  }

  private Point point1;
  private Point point2;
  private Point point3;

  public Triangle() {

  }



  /**
   * Provide access to Spring container
   * @param applicationContext Provide access to ApplicationContext on the class
   * @throws BeansException
   */
  @Override
  public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
    this.context = applicationContext;
  }

  /**
   * BeanNameAware provides access to Bean name of this class.
   * Spring will initialize the default bean name before injecting properties
   * @param beanName
   */
  @Override
  public void setBeanName(String beanName) {

    // Here we have access to the bean name
    LOGGER.info("Bean name is :  {}", beanName);

    // Here, we can manipulate
    this.beanName = beanName;
  }

  public void setPoints() {
    LOGGER.info("Triangle - set points using context");
    this.point1 = context.getBean("point1-aware", Point.class);
    this.point2 = context.getBean("point2-aware", Point.class);
    this.point3 = context.getBean("point3-aware", Point.class);
  }

  public void draw(){
    System.out.println("drawing triangle bean name " + beanName);
    System.out.println("drawing triangle point 1 x " + point1.x + " y " + point1.y);
    System.out.println("drawing triangle point 2 x " + point2.x + " y " + point2.y);
    System.out.println("drawing triangle point 3 x " + point3.x + " y " + point3.y);


  }

  public Point getPoint1() {
    return point1;
  }

  public void setPoint1(Point point1) {
    System.out.println("Triangle - set point 1 using context : " + point1 );
    this.point1 = point1;
  }

  public Point getPoint2() {
    return point2;
  }

  public void setPoint2(Point point2) {
    System.out.println("Triangle - set point 2 using context : " + point2 );

    this.point2 = point2;
  }

  public Point getPoint3() {
    return point3;
  }

  public void setPoint3(Point point3) {
    System.out.println("Triangle - set point 3 using context : " + point3 );

    this.point3 = point3;
  }
}
