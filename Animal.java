package task_5;

public abstract class Animal {
    private String name;
    private String color;
    private int age;

    public Animal() {
        this("Unnamed", "unknown", 0);
    }

    public Animal(String name, String color, int age) {
        this.name = name;
        this.color = color;
        this.age = Math.max(0, age);
    }

    // getters / setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = Math.max(0, age);
    }

    // Каждый подкласс реализует свой звук
    public abstract String sound();

    // Поведение по умолчанию: как передвигается (можно переопределить)
    public String move() {
        return "move in some way";
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "[name=" + name
                + ", color=" + color
                + ", age=" + age + "]";
    }
}
