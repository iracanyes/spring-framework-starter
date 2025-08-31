/**
 * Bean Post Processor
 * BeanPostProcessor interface provides 2 callback method signature
 * - postProcessorBeforeInitialization => called before bean initialization
 * - postProcessorAfterInitialization => called after bean initialization
 *
 */
package io.javabrains.springframeworkstarter.ioc.xml.postprocessor;

import io.javabrains.springframeworkstarter.ioc.xml.beanlifecycle.Triangle1;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

public class DisplayNameBeanPostProcessor implements BeanPostProcessor {
  @Override
  public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
    System.out.println("BeanPostProcessor before initialization ... " + beanName);

    if(bean instanceof Triangle1 triangle1){
      System.out.println("Bean received - " + beanName + " ... \n" + triangle1);
    }

    // Here we returned the bean so Spring continue its configuration
    return BeanPostProcessor.super.postProcessBeforeInitialization(bean, beanName);
  }

  @Override
  public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
    System.out.println("BeanPostProcessor after initialization ... " + beanName );

    if(bean instanceof Triangle1 triangle1){
      System.out.println("Bean received - " + beanName + " ... \n" + triangle1);
    }
    // Here we returned the bean so Spring continue its configuration
    return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
  }
}
