package task_4;

public class TestShape {
    public static void main(String[] args) {
        System.out.println("=== Test Shape ===");
        Shape s1 = new Shape();
        System.out.println(s1); // default
        s1.setColor("red");
        s1.setFilled(false);
        System.out.println("After set: " + s1);
        System.out.println("color = " + s1.getColor() + ", filled = " + s1.isFilled());

        System.out.println("\n=== Test Circle ===");
        Circle c1 = new Circle();
        System.out.println(c1);
        Circle c2 = new Circle(2.5, "blue", false);
        System.out.println(c2);
        System.out.printf("c2 area = %.4f, perimeter = %.4f%n", c2.getArea(), c2.getPerimeter());

        System.out.println("\n=== Test Rectangle ===");
        Rectangle r1 = new Rectangle();
        System.out.println(r1);
        Rectangle r2 = new Rectangle(2.0, 3.5, "yellow", true);
        System.out.println(r2);
        System.out.printf("r2 area = %.4f, perimeter = %.4f%n", r2.getArea(), r2.getPerimeter());

        System.out.println("\n=== Test Square ===");
        Square sq1 = new Square();
        System.out.println(sq1);
        Square sq2 = new Square(4.0, "purple", false);
        System.out.println(sq2);
        System.out.println("sq2 getSide = " + sq2.getSide());
        sq2.setSide(5.0);
        System.out.println("after setSide(5.0): " + sq2);
        sq2.setWidth(2.0); // overridden -> changes both width and length
        System.out.println("after setWidth(2.0): " + sq2);
        System.out.printf("sq2 area = %.4f, perimeter = %.4f%n", sq2.getArea(), sq2.getPerimeter());
    }
}
