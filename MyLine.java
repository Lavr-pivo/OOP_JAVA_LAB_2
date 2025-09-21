package task_2;

public class MyLine {
    private MyPoint begin;
    private MyPoint end;

    // конструкторы
    public MyLine() {
        this.begin = new MyPoint(0, 0);
        this.end = new MyPoint(1, 1);
    }

    public MyLine(MyPoint begin, MyPoint end) {
        // создаём новые объекты, чтобы защищать внутреннее состояние от внешних изменений
        this.begin = new MyPoint(begin.getX(), begin.getY());
        this.end = new MyPoint(end.getX(), end.getY());
    }

    public MyLine(int x1, int y1, int x2, int y2) {
        this.begin = new MyPoint(x1, y1);
        this.end = new MyPoint(x2, y2);
    }

    // getters
    public MyPoint getBegin() {
        // возвращаем копию, чтобы не давать прямой доступ к внутренним объектам
        return new MyPoint(begin.getX(), begin.getY());
    }

    public MyPoint getEnd() {
        return new MyPoint(end.getX(), end.getY());
    }

    // setters
    public void setBegin(MyPoint begin) {
        this.begin = new MyPoint(begin.getX(), begin.getY());
    }

    public void setEnd(MyPoint end) {
        this.end = new MyPoint(end.getX(), end.getY());
    }

    // begin X/Y
    public int getBeginX() {
        return begin.getX();
    }
    public int getBeginY() {
        return begin.getY();
    }
    public void setBeginX(int x) {
        begin.setX(x);
    }
    public void setBeginY(int y) {
        begin.setY(y);
    }
    public int[] getBeginXY() {
        return begin.getXY();
    }
    public void setBeginXY(int x, int y) {
        begin.setXY(x, y);
    }

    // end X/Y
    public int getEndX() {
        return end.getX();
    }
    public int getEndY() {
        return end.getY();
    }
    public void setEndX(int x) {
        end.setX(x);
    }
    public void setEndY(int y) {
        end.setY(y);
    }
    public int[] getEndXY() {
        return end.getXY();
    }
    public void setEndXY(int x, int y) {
        end.setXY(x, y);
    }

    // длина линии
    public double getLength() {
        return begin.distance(end);
    }

    // угол наклона (градиент) в радианах (atan2)
    public double getGradient() {
        double dx = end.getX() - begin.getX();
        double dy = end.getY() - begin.getY();
        return Math.atan2(dy, dx);
    }

    @Override
    public String toString() {
        return "MyLine[begin=" + begin.toString() + ",end=" + end.toString() + "]";
    }
}
