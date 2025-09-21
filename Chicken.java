package task_5;

public class Chicken extends Animal {
    private boolean canFly;

    public Chicken() {
        this("Chicken", "white", 1, false);
    }

    public Chicken(String name, String color, int age, boolean canFly) {
        super(name, color, age);
        this.canFly = canFly;
    }

    public boolean isCanFly() {
        return canFly;
    }
    public void setCanFly(boolean canFly) {
        this.canFly = canFly;
    }

    @Override
    public String sound() {
        return "Cluck";
    }

    @Override
    public String move() {
        return canFly ? "flutter and short flight" : "walk and scratch";
    }

    public String layEgg() {
        return "Laid an egg!";
    }

    @Override
    public String toString() {
        return super.toString().replace("]", ", canFly=" + canFly + "]");
    }
}
