package task_5;

public class Dog extends Animal {
    private String breed;

    public Dog() {
        this("Doggy", "brown", 1, "Unknown");
    }

    public Dog(String name, String color, int age, String breed) {
        super(name, color, age);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }
    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String sound() {
        return "Woof";
    }

    @Override
    public String move() {
        return "run";
    }

    @Override
    public String toString() {
        return super.toString().replace("]", ", breed=" + breed + "]");
    }
}
