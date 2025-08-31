package io.javabrains.springframeworkstarter.ioc.xml.beanscope;

public class Triangle {
  public static class Point{
    private int x;
    private int y;

    public int getX() {
      return x;
    }

    public void setX(int x) {
      this.x = x;
    }

    public int getY() {
      return y;
    }

    public void setY(int y) {
      this.y = y;
    }
  }

  private Point pointATr;
  private Point pointBTr;
  private Point pointCTr;

  public Point getPointATr() {
    return pointATr;
  }

  public void setPointATr(Point pointATr) {
    this.pointATr = pointATr;
  }

  public Point getPointBTr() {
    return pointBTr;
  }

  public void setPointBTr(Point pointBTr) {
    this.pointBTr = pointBTr;
  }

  public Point getPointCTr() {
    return pointCTr;
  }

  public void setPointCTr(Point pointCTr) {
    this.pointCTr = pointCTr;
  }
}
