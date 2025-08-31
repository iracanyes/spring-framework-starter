package io.javabrains.springframeworkstarter.i18n;

import io.javabrains.springframeworkstarter.common.Point;
import io.javabrains.springframeworkstarter.common.Shape;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

@Component("circle-i18n")
public class Circle implements Shape {
  private static final Logger LOGGER = LoggerFactory.getLogger(Circle.class);
  private MessageSource messageSource;
  private Point center;

  /**
   * Here we use Constructor injection
   * @param messageSource
   * @param center
   */
  public Circle(MessageSource messageSource, Point center) {
    this.messageSource = messageSource;
    this.center = center;
  }

  public MessageSource getMessageSource() {
    return messageSource;
  }

  public void setMessageSource(MessageSource messageSource) {
    this.messageSource = messageSource;
  }

  public Point getCenter() {
    return center;
  }


  public void setCenter(Point center) {
    this.center = center;
  }

  @Override
    public void draw() {
      System.out.println(messageSource.getMessage("greeting", null, "Default greeting value", null));
      System.out.println(messageSource.getMessage("circle.draw", null, "Drawing Circle ... ", null));
      System.out.println(messageSource.getMessage(
        "circle.center-point",
        new Double[]{this.center.getX(), this.center.getY()},
        "Default greeting value",
        null
      ));
    }
}
