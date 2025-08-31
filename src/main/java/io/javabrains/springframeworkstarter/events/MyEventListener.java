/**
 * You need to register this EventListener implementation as bean
 * in order to enable the event listener
 */
package io.javabrains.springframeworkstarter.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
public class MyEventListener implements ApplicationListener<ApplicationEvent> {
  private static final Logger LOGGER = LoggerFactory.getLogger(MyEventListener.class);

  /**
   * This method is called by Spring when any application event is published
   * By default, it catch all application event as no other event are published
   * @param event
   */
  @Override
  public void onApplicationEvent(ApplicationEvent event) {
    LOGGER.info("\nApplication Event: \n{}",event.toString());
  }
}
