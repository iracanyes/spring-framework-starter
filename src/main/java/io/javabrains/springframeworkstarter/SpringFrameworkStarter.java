package io.javabrains.springframeworkstarter;


import io.javabrains.springframeworkstarter.events.EventHandling;

public class SpringFrameworkStarter {

  public static void main(String[] args) {

    // Bean factory usage
    //BeanFactoryTest.test();

    // Object injection
    //ObjectInjectionTest.test();

    // Inner bean injection
    //InnerBeanTest.test();

    // Collection injection
    //CollectionInjectionTest.test();

    // ApplicationContextAware
    //ApplicationContextAwareTesting.test();

    // Bean definition inheritance
    //BeanDefinitionInheritance.test();

    // Bean lifecycle and BeanPostProcessor and BeanFactoryPostProcessor
    //BeanLifecycle.test();


    // Bean factory post processor
    //BeanFactoryPostProcessorTest.test();

    // Interface oriented programming
    //InterfaceOrientedProgramming.test();

    // Required annotation
    //RequiredBeanTest.test();

    // Autowired annotation
    //AutowiredTest.test();

    // JSR-250 Annotations
    // Require package jakarta.annotation-api
    //JSR250Annotations.test();

    // Internationalization
    //Internationalization.test();

    // Event Handling
    EventHandling.test();
  }
}
