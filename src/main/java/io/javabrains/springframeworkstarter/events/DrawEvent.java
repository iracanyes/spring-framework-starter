package io.javabrains.springframeworkstarter.events;

import org.springframework.context.ApplicationEvent;

import java.time.Clock;

public class DrawEvent extends ApplicationEvent {
  public DrawEvent(Object source) {
    super(source);
  }

  public DrawEvent(Object source, Clock clock) {
    super(source, clock);
  }

  @Override
  public String toString() {
    return "Draw event occurred: DrawEvent{source=" + this.source.toString()  + "}";
  }
}
