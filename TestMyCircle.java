package task_3;

public class TestMyCircle {
    public static void main(String[] args) {
        // 1) тест конструкторов и toString
        MyCircle c1 = new MyCircle(2, 3, 5);
        System.out.println("c1: " + c1);

        MyPoint p = new MyPoint(4, -1);
        MyCircle c2 = new MyCircle(p, 3);
        System.out.println("c2: " + c2);

        MyCircle cDefault = new MyCircle();
        System.out.println("default: " + cDefault);

        // 2) тест геттеров/сеттеров центра и радиуса
        System.out.println("c1 centerX = " + c1.getCenterX() + ", centerY = " + c1.getCenterY());
        c1.setCenterXY(10, 10);
        c1.setRadius(7);
        System.out.println("c1 after setCenterXY and setRadius: " + c1);

        // 3) area и circumference
        System.out.printf("c1 area = %.4f%n", c1.getArea());
        System.out.printf("c1 circumference = %.4f%n", c1.getCircumference());

        // 4) distance between centers
        System.out.printf("Distance between c1 and c2 = %.4f%n", c1.distance(c2));

        // 5) проверка, что переданный MyPoint в конструктор не изменяет центр после изменения p
        p.setXY(999, 999);
        System.out.println("After modifying original point p: p=" + p + ", c2=" + c2);

        // 6) проверка защиты getCenter (возвращается копия)
        MyPoint centerOfC2 = c2.getCenter();
        centerOfC2.setXY(-50, -50); // не должно менять c2
        System.out.println("Modified returned center: " + centerOfC2 + ", c2 remains: " + c2);

        // 7) попытка установить отрицательный радиус (ожидается исключение)
        try {
            c2.setRadius(-5);
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught expected exception when setting negative radius: " + ex.getMessage());
        }
    }
}
