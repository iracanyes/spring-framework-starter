package io.javabrains.springframeworkstarter.ioc.xml.collectionInjection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CollectionInjectionTest {
  private static final Logger LOGGER = LoggerFactory.getLogger(CollectionInjectionTest.class);

  public static void test(){
    ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

    Triangle triangle = (Triangle) context.getBean("triangle-point-collection");
    System.out.println("========== Collection injection ==============================");
    triangle.draw();
  }
}
