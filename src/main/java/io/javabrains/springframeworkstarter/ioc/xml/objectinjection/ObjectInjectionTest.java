package io.javabrains.springframeworkstarter.ioc.xml.objectinjection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ObjectInjectionTest {
  private static final Logger LOGGER = LoggerFactory.getLogger(ObjectInjectionTest.class.getSimpleName());

  public static void test(){
    ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");


    Triangle triangle = context.getBean(Triangle.class);

    System.out.println("========== Object injection ==============================");
    triangle.draw();

    Triangle1 triangle1 = (Triangle1) context.getBean("triangle1");
    triangle1.draw();
  }
}
