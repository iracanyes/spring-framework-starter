package io.javabrains.springframeworkstarter.ioc.xml.beanfactorypostprocessor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BeanFactoryPostProcessorTest {
  public static void test(){
    System.out.println("=============================== Bean Factory Post Processor =====================================");
    ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
    Triangle triangle = (Triangle) context.getBean("triangle-bean-factory-post-processor");
    triangle.draw();
  }
}
