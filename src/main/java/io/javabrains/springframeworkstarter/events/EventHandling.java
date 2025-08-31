/**
 * There are 3 core elements when it comes to event handling:
 *  - EventPublisher
 *  - EventListener
 *  - Event
 *  Spring provides interfaces for this purpose:
 *  - ApplicationListener : Allow to listen to events
 *  - ApplicationEventPublisher : Allow to push events
 *  Spring provides also the class ApplicationEvent
 *
 */
package io.javabrains.springframeworkstarter.events;

import io.javabrains.springframeworkstarter.config.AppConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;

public class EventHandling {
  private static final Logger LOGGER = LoggerFactory.getLogger(EventHandling.class);

  public static void test(){
    ApplicationContext context = AppConfig.getContext();



    System.out.println("============================= Event Handling ======================================= ");
    Circle circle = (Circle) context.getBean("circle-events");
    circle.draw();
  }
}
