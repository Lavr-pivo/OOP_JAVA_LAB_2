package task_3;

public class MyPoint {
    private int x;
    private int y;

    public MyPoint() {
        this(0, 0);
    }

    public MyPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // getters
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

    // setters
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }

    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // returns {x, y}
    public int[] getXY() {
        return new int[]{x, y};
    }

    // distance to origin
    public double distance() {
        return Math.sqrt(x * x + y * y);
    }

    // distance to given x,y
    public double distance(int x, int y) {
        int dx = this.x - x;
        int dy = this.y - y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // distance to another MyPoint
    public double distance(MyPoint another) {
        return distance(another.x, another.y);
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}
