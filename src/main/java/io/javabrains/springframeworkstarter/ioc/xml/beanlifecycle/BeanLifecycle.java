/**
 * Closing the context using AbstractApplicationContext
 * Register a shutdown hook which will be used to close the context at the end of the main method
 * Web and Entreprise application doesn't need a shutdown hook, Spring can close the context for them
 * but in case of a desktop application, we need to register the shutdown hook
 *
 * Bean init and destroy method can be defined globally and Spring will look for those method in each bean
 * {@code <beans default-init-method="myInit" default-destroy-method="cleanUp" ></beans>}
 * if we add those method in our bean Spring will call the at init and destroy time
 *
 * InitializingBean callback method is called before the globally configured init method "myInit"
 * DisposableBean callbacl method is called before the globally configured destroy method "cleanUp"
 */
package io.javabrains.springframeworkstarter.ioc.xml.beanlifecycle;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BeanLifecycle {
  public static final Logger LOGGER = LoggerFactory.getLogger(BeanLifecycle.class);

  public static void test(){
    System.out.println("=============== Bean lifecycle ===================");

    // Close the application context
    //
    AbstractApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
    // Here we register the shutdown hook
    // which call the destroy method on each bean registered
    context.registerShutdownHook();


    Triangle triangle = context.getBean(Triangle.class);
    triangle.draw();

    Triangle1 triangle1 = context.getBean(Triangle1.class);
    triangle1.draw();

  }
}
