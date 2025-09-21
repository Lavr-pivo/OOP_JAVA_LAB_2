package task_3;

public class MyCircle {
    private MyPoint center;
    private int radius;

    // Constructor using x,y,radius
    public MyCircle(int x, int y, int radius) {
        this.center = new MyPoint(x, y);
        setRadius(radius); // validate via setter
    }

    // Constructor using MyPoint and radius
    public MyCircle(MyPoint center, int radius) {
        // создаём копию точки, чтобы внешние изменения не меняли внутренний центр
        this.center = new MyPoint(center.getX(), center.getY());
        setRadius(radius);
    }

    // Default constructor: center (0,0), radius 1
    public MyCircle() {
        this(0, 0, 1);
    }

    // getters / setters
    public MyPoint getCenter() {
        // возвращаем копию для безопасности (инкапсуляция)
        return new MyPoint(center.getX(), center.getY());
    }

    public void setCenter(MyPoint center) {
        this.center = new MyPoint(center.getX(), center.getY());
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius cannot be negative");
        }
        this.radius = radius;
    }

    // Удобные методы доступа к координатам центра
    public int getCenterX() {
        return center.getX();
    }

    public int getCenterY() {
        return center.getY();
    }

    public void setCenterX(int x) {
        center.setX(x);
    }

    public void setCenterY(int y) {
        center.setY(y);
    }

    public int[] getCenterXY() {
        return center.getXY();
    }

    public void setCenterXY(int x, int y) {
        center.setXY(x, y);
    }

    // toString: "MyCircle[radius=r,center=(x,y)]"
    @Override
    public String toString() {
        return "MyCircle[radius=" + radius + ",center=" + center.toString() + "]";
    }

    // area and circumference
    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {
        return 2 * Math.PI * radius;
    }

    // distance between centers of two circles
    public double distance(MyCircle another) {
        return this.center.distance(another.center);
    }
}
