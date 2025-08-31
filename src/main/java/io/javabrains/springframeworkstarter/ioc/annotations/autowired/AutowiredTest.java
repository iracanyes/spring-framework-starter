/**
 * {@code @Autowired} annotatation is also a post processor which looks for {@code @Autowired} annotations placed on:
 *    - properties :
 *    - constructors: Inject beans as constructors' arguments
 *    - methods: Inject the bean as argument of the method
 *
 * {@code AutowiredAnnotationPostProcessor} will look
 *    1. by type and if it found ONLY one bean with that type, it inject it.
 *    2. If multiple bean of the same type exist, it will look for the bean id or name which is the same as property name
 *    3. If nothing is found or multiple bean have the same type and id or name, it looks by Qualifier value
 */
package io.javabrains.springframeworkstarter.ioc.annotations.autowired;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AutowiredTest {
  public static void test(){
    ApplicationContext context = new ClassPathXmlApplicationContext("classpath:spring.xml");

    //Circle circle = (Circle) context.getBean("circle-autowired");
    //circle.draw();

    // Test @Qualifier annotation
    Circle circle1 = (Circle) context.getBean("circle1-autowired");
    circle1.draw();
  }
}
