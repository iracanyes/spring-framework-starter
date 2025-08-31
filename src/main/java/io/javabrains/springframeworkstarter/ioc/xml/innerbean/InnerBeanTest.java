package io.javabrains.springframeworkstarter.ioc.xml.innerbean;

import io.javabrains.springframeworkstarter.ioc.xml.objectinjection.Triangle1;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import static io.javabrains.springframeworkstarter.ioc.xml.innerbean.Triangle.Point;

public class InnerBeanTest {
  private static final Logger LOGGER = LoggerFactory.getLogger(InnerBeanTest.class);

  public static void test() {
    ApplicationContext applicationContext = new ClassPathXmlApplicationContext("spring.xml");

    Triangle triangle = applicationContext.getBean(Triangle.class);

    System.out.println("========== Inner Bean injection ==============================");
    triangle.draw();

    Point point1 = new Point(30,0);
    Point point2 = new Point(0,30);
    Point point3 = new Point(0,-30);

    triangle.setPoint1(point1);
    triangle.setPoint2(point2);
    triangle.setPoint3(point3);

    triangle.draw();

    System.out.println("========== Bean alias ==============================");
    Triangle triangleAlias = (Triangle) applicationContext.getBean("triangle-static-innerbean");
    triangleAlias.draw();

    System.out.println("========== Idref ==============================");
    Triangle1 triangle1 = (Triangle1) applicationContext.getBean("triangle1");
    triangle1.draw();


  }
}
