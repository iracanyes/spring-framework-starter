package io.javabrains.springframeworkstarter.ioc.annotations.requiredbean;

import io.javabrains.springframeworkstarter.ioc.annotations.autowired.Shape;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class RequiredBeanTest {
  public static void test(){
    System.out.println("====================== Required properties using constructor injection =======================");
    ApplicationContext context = new ClassPathXmlApplicationContext("classpath:spring.xml");

    Shape shapeCircle = (Shape) context.getBean("circle-annotation");
    shapeCircle.draw();



  }
}
