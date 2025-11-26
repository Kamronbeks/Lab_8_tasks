public class second_task {
    public static void main(String[] args) {

        Animal[] animals = {
                new Dog("Rex"),
                new Pigeon("Pigi"),
                new Blowfish("Bloo")
        };

        for (Animal a : animals) {
            a.move();
        }

        for (Animal a : animals) {
            AnimalName.name(a.getName());
        }

        AnimalBehavior[] behaviors = {
                new Dog("Rex"),
                new Pigeon("Pigi"),
                new Blowfish("Bloo")
        };

        behaviors[0].sleep();
        behaviors[1].sleep();
        behaviors[2].sleep();
    }
}

abstract class Animal implements AnimalMove {
    protected String name;
    public Animal(String name) { this.name = name; }
    public String getName() { return name; }
}

class Dog extends Animal implements AnimalBehavior {
    public Dog(String name) { super(name); }
    public void sleep() { System.out.println("Dog sleeps"); }
    public void move() { System.out.println("Dog runs"); }
}

class Pigeon extends Animal implements AnimalBehavior {
    public Pigeon(String name) { super(name); }
    public void sleep() { System.out.println("Pigeon sleeps"); }
    public void move() { System.out.println("Pigeon flies"); }
}

class Blowfish extends Animal implements AnimalBehavior {
    public Blowfish(String name) { super(name); }
    public void sleep() { System.out.println("Blowfish sleeps"); }
    public void move() { System.out.println("Blowfish swims"); }
}

interface AnimalBehavior {
    void sleep();
}

interface AnimalMove {
    default void move() {
        System.out.println(this.getClass().getSimpleName() + " moves");
    }
}

interface AnimalName {
    static void name(String name) {
        System.out.println("Animal name: " + name);
    }
}
