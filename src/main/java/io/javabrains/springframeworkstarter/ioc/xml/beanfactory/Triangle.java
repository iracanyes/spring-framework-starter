package io.javabrains.springframeworkstarter.ioc.xml.beanfactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Triangle {
  private static final Logger logger = LoggerFactory.getLogger(Triangle.class.getSimpleName());

  private final String type;
  private final int height;

  public Triangle(int height) {
    this.height = height;
    this.type = "triangle";
  }

  public Triangle(String type, int height) {
    this.type = type;
    this.height = height;
  }

  public int getHeight() {
    return height;
  }



  public void draw(){
    logger.info("draw a triangle{type=" + this.type + "height=" + this.height + "}");
  }
}
