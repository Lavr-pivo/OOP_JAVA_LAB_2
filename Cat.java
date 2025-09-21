package task_5;

public class Cat extends Animal {
    private boolean indoor; // true — домашний

    public Cat() {
        this("Kitty", "grey", 1, true);
    }

    public Cat(String name, String color, int age, boolean indoor) {
        super(name, color, age);
        this.indoor = indoor;
    }

    public boolean isIndoor() {
        return indoor;
    }
    public void setIndoor(boolean indoor) {
        this.indoor = indoor;
    }

    @Override
    public String sound() {
        return "Meow";
    }

    @Override
    public String move() {
        return "walk gracefully";
    }

    @Override
    public String toString() {
        return super.toString().replace("]", ", indoor=" + indoor + "]");
    }
}
