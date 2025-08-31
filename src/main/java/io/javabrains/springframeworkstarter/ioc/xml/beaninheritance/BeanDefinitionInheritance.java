package io.javabrains.springframeworkstarter.ioc.xml.beaninheritance;

import io.javabrains.springframeworkstarter.ioc.xml.applicationcontextaware.Triangle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BeanDefinitionInheritance {
  private static final Logger LOGGER = LoggerFactory.getLogger(BeanDefinitionInheritance.class.getSimpleName());
  public static void test(){
    ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

    System.out.println("================== Bean Definition inheritance ===========================");
    // Point are injected using context
    LOGGER.info("Context getBean : childtriangle");
    Triangle triangle = (Triangle) context.getBean("childtriangle");
    // Here we inject the Point objects using ApplcationContextAware
    LOGGER.info("Triangle set points using ApplicationContextAware");
    triangle.setPoints();
    triangle.draw();
  }
}
