package io.javabrains.springframeworkstarter.config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class AppConfig {
  private static AbstractApplicationContext context;
  public static ApplicationContext getContext(){
    if(context == null){
      context = new ClassPathXmlApplicationContext("classpath:spring.xml");
    }

    return context;
  }

  public static AbstractApplicationContext getAbstractContext(){
    if(context == null){
      context = new ClassPathXmlApplicationContext("classpath:spring.xml");
      context.registerShutdownHook();
    }

    return context;
  }
}
