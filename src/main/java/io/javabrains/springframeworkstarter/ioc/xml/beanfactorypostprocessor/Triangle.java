package io.javabrains.springframeworkstarter.ioc.xml.beanfactorypostprocessor;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import java.util.ArrayList;
import java.util.List;

public class Triangle implements InitializingBean, DisposableBean {


  public static class Point{
    private int x;
    private int y;

    public int getY() {
      return y;
    }

    public void setY(int y) {
      this.y = y;
    }

    public int getX() {
      return x;
    }

    public void setX(int x) {
      this.x = x;
    }

    @Override
    public String toString() {
      return "Point{" +
        "x=" + x +
        ", y=" + y +
        '}';
    }
  }

  private List<Point> points = new ArrayList<>(3);

  public List<Point> getPoints() {
    return points;
  }

  public void setPoints(List<Point> points) {
    System.out.println("Set points using context");
    this.points = points;
  }

  public void draw(){
    System.out.println("Drawing points of the triangle...");
    for(Point point:points){
      System.out.println(point);
    }
  }

  @Override
  public String toString() {
    return "Triangle{" +
      "points=" + points +
      '}';
  }

  /**
   * This method will be called after properties set
   * @throws Exception
   */
  @Override
  public void afterPropertiesSet() throws Exception {
    System.out.println("afterPropertiesSet\nInitializingBean init method called for Triangle");
  }

  /**
   * DisposableBean method allow to register a destroy method which will be called at the end of the main method
   * @throws Exception
   */
  @Override
  public void destroy() throws Exception{
    System.out.println("DisposableBean destroy method called for Triangle");

  }
}
