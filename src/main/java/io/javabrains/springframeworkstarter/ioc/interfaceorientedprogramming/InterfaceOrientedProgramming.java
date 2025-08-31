package io.javabrains.springframeworkstarter.ioc.interfaceorientedprogramming;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class InterfaceOrientedProgramming {
  public static void test(){
    System.out.println("=========================== Interface oriented programming =====================================");
    ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
    Shape shape = (Shape) context.getBean("triangle-interface-oriented");
    shape.draw();

    Shape shape2 = (Shape) context.getBean("circle-interface-oriented");
    shape2.draw();
  }
}
