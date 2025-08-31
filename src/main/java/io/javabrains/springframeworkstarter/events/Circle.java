/**
 *
 * The ApplicationEventPublisherAware tell Spring to provides
 * the ApplicationEventPublisher bean to this class.
 *
 * In reality, Spring provides ApplicationContext object which implements ApplicationEventPublisher
 * and provides a method publishEvent(ApplicationEvent) implementation
 */
package io.javabrains.springframeworkstarter.events;

import io.javabrains.springframeworkstarter.common.Point;
import io.javabrains.springframeworkstarter.common.Shape;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;
import org.springframework.stereotype.Component;

@Component("circle-events")
public class Circle implements Shape, ApplicationEventPublisherAware {
  private Point center;
  private double radius;
  private ApplicationEventPublisher applicationEventPublisher;

  public Point getCenter() {
    return center;
  }

  /**
   * {@code @Resource} will looks for a bean id, name or alias equal to the property name.
   * @param center
   */
  @Resource(name = "center-jsr-250")
  public void setCenter(Point center) {
    this.center = center;
  }

  public double getRadius() {
    return radius;
  }

  public void setRadius(double radius) {
    this.radius = radius;
  }

  public ApplicationEventPublisher getApplicationEventPublisher() {
    return applicationEventPublisher;
  }

  /**
   * {@code ApplicationEventPublisherAware} tell Spring to provide ApplicationEventPublisher bean
   * to this class.
   * @param applicationEventPublisher
   */
  @Override
  public void setApplicationEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
    this.applicationEventPublisher = applicationEventPublisher;
  }

  @Override
  public void draw() {
    System.out.println("Drawing Circle ... ");
    System.out.println("Circle: center point is - " + center);
    System.out.println("Circle: radius is - " + radius);

    // Publishing an event
    DrawEvent drawEvent = new DrawEvent(this);
    applicationEventPublisher.publishEvent(drawEvent);
  }

  @PostConstruct
  public void initialize(){
    System.out.println("Initializing Circle ... ");
  }

  @PreDestroy
  public void destroy(){
    System.out.println("Destroying Circle ... ");
  }
}
