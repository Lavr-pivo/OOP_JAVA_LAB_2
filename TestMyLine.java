package task_2;

public class TestMyLine {
    public static void main(String[] args) {
        // 1) тест конструкторов и toString
        MyPoint p1 = new MyPoint(2, 3);
        MyPoint p2 = new MyPoint(5, 7);
        MyLine line1 = new MyLine(p1, p2);
        System.out.println("line1: " + line1);

        MyLine line2 = new MyLine(0, 0, 3, 4);
        System.out.println("line2: " + line2);

        // 2) тест геттеров begin/end и координат
        System.out.println("line1 begin: " + line1.getBegin());
        System.out.println("line1 end: " + line1.getEnd());
        System.out.println("beginX: " + line1.getBeginX() + ", beginY: " + line1.getBeginY());
        System.out.println("endX: " + line1.getEndX() + ", endY: " + line1.getEndY());

        // 3) тест setBegin/setEnd и setXY
        line1.setBeginXY(10, 10);
        line1.setEndX(13);
        line1.setEndY(14);
        System.out.println("После изменений line1: " + line1);

        // 4) длина и градиент
        System.out.printf("Длина line1 = %.4f%n", line1.getLength());
        System.out.printf("Градиент (рад) line1 = %.4f%n", line1.getGradient());

        // 5) проверка неизменности внутреннего состояния (копирование в конструкторе)
        p1.setXY(100, 100); // если MyLine сделал копии в конструкторе, line1 не поменяется
        System.out.println("После изменения p1: p1=" + p1 + ", line1=" + line1);

        // 6) тест геттеров массивов координат
        int[] bxy = line2.getBeginXY();
        int[] exy = line2.getEndXY();
        System.out.println("line2 beginXY: (" + bxy[0] + "," + bxy[1] + ")");
        System.out.println("line2 endXY: (" + exy[0] + "," + exy[1] + ")");

        // 7) ещё проверка: setBegin и getBegin (через копии)
        MyPoint newBegin = new MyPoint(-1, -1);
        line2.setBegin(newBegin);
        System.out.println("line2 после setBegin: " + line2);
        newBegin.setXY(999, 999); // не должно менять line2, если setBegin копирует
        System.out.println("newBegin изменён: " + newBegin + ", line2 остаётся: " + line2);
    }
}
