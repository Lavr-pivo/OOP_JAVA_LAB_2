package task_5;

public class TestAnimal {
    public static void main(String[] args) {
        Animal[] zoo = new Animal[5];
        zoo[0] = new Dog("Buddy", "golden", 4, "Golden Retriever");
        zoo[1] = new Cat("Luna", "black", 2, true);
        zoo[2] = new Tiger("Shere Khan", "orange-black", 5, 220.5);
        zoo[3] = new Chicken("Chick", "white", 1, false);
        zoo[4] = new Dog("Rex", "brown", 3, "Mixed");

        // Вывод и демонстрация полиморфизма
        for (Animal a : zoo) {
            System.out.println(a);                          // toString()
            System.out.println("  sound(): " + a.sound());  // полиморфный вызов
            System.out.println("  move(): " + a.move());
            if (a instanceof Chicken) {
                Chicken ch = (Chicken) a;
                System.out.println("  special: " + ch.layEgg());
            }
            if (a instanceof Dog) {
                Dog d = (Dog) a;
                System.out.println("  breed: " + d.getBreed());
            }
            System.out.println();
        }

        // Доп. проверки геттеров/сеттеров и instanceof
        Dog d0 = (Dog) zoo[0];
        d0.setBreed("English Setter");
        System.out.println("After breed change: " + d0);

        // Демонстрация, что методы суперкласса доступны
        zoo[1].setColor("white"); // Cat как Animal
        System.out.println("Cat after color change: " + zoo[1]);
    }
}
