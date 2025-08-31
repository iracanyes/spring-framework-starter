package io.javabrains.springframeworkstarter.ioc.xml.applicationcontextaware;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ApplicationContextAwareTesting {
  private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationContextAwareTesting.class.getSimpleName());

  public static void test(){
    ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

    Triangle triangle = (Triangle) context.getBean("triangle-aware");

    triangle.setPoints();
    triangle.draw();
  }
}
