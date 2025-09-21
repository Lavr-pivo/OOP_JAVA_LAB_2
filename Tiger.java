package task_5;

public class Tiger extends Animal {
    private double weight; // kg

    public Tiger() {
        this("Tiger", "orange-black", 3, 150.0);
    }

    public Tiger(String name, String color, int age, double weight) {
        super(name, color, age);
        this.weight = Math.max(0.0, weight);
    }

    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        this.weight = Math.max(0.0, weight);
    }

    @Override
    public String sound() {
        return "Roar";
    }

    @Override
    public String move() {
        return "stalk and sprint";
    }

    @Override
    public String toString() {
        return super.toString().replace("]", ", weight=" + weight + "kg]");
    }
}
