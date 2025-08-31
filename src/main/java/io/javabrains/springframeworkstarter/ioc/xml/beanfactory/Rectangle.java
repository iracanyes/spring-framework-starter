/**
 * Setter injection
 * Here the property "type" is assigned a valua via its setter property
 */
package io.javabrains.springframeworkstarter.ioc.xml.beanfactory;

public class Rectangle {
  private String type;

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public void draw(){
    System.out.println("Rectangle " + type + " drawn!");
  }
}
