/**
 * Spring Boot supports localized messages so that your application can cater to users of different language preferences.
 * By default, Spring Boot looks for the presence of a messages resource bundle at the root of the classpath
 */
package io.javabrains.springframeworkstarter.i18n;

import io.javabrains.springframeworkstarter.config.AppConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;

public class Internationalization {
  private static final Logger LOGGER = LoggerFactory.getLogger(Internationalization.class);
  public static void test(){
    ApplicationContext context = AppConfig.getContext();

    System.out.println("=========================== i18n - Internationalization ===========================================");
    // Retrieve i18n message
    // context.getMessage takes multiple argument:
    //  - message identifier
    //  - array of message properties
    //  - Default value
    //  -
    String greeting = context.getMessage("greeting", null, "Default greeting value", null);

    LOGGER.info(greeting);
    Circle circle = context.getBean(Circle.class);
    circle.draw();
  }
}
