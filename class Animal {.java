class Animal {
    public int age;
    public String gender;

    public Animal(int age, String gender) {
        this.age = age;git add
        this.gender = gender;
    }

    public void isMammal() {
        System.out.println("Animal isMammal method called");
    }

    public void mate() {
        System.out.println("Animal mate method called");
    }
}

class Duck extends Animal {
    public String beakColor = "yellow";

    public Duck(int age, String gender, String beakColor) {
        super(age, gender);
        this.beakColor = beakColor;
    }

    public void swim() {
        System.out.println("Duck is swimming");
    }

    public void quack() {
        System.out.println("Duck is quacking");
    }
}

class Fish extends Animal {
    private int sizeInFt;
    private boolean canEat;

    public Fish(int age, String gender, int sizeInFt, boolean canEat) {
        super(age, gender);
        this.sizeInFt = sizeInFt;
        this.canEat = canEat;
    }

    private void swim() {
        System.out.println("Fish is swimming privately");
    }

    public void callPrivateSwim() {
        swim();
    }
}

class Zebra extends Animal {
    private boolean is_wild;

    public Zebra(int age, String gender, boolean is_wild) {
        super(age, gender);
        this.is_wild = is_wild;
    }

    public void run() {
        System.out.println("Zebra is running");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal(5, "Male");
        animal.isMammal();
        animal.mate();

        Duck duck = new Duck(2, "Female", "yellow");
        duck.isMammal();
        duck.mate();
        duck.swim();
        duck.quack();

        Fish fish = new Fish(1, "Male", 3, true);
        fish.isMammal();
        fish.mate();
        fish.callPrivateSwim();

        Zebra zebra = new Zebra(4, "Female", true);
        zebra.isMammal();
        zebra.mate();
        zebra.run();
    }
}