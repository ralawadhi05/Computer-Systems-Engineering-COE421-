abstract class Individual {
    protected String name;
    protected int age;
    protected String gender;

    public Individual() {
        this.name = "Unknown";
        this.age = 0;
        this.gender = "Unkown";
    }
    public Individual(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    public abstract void speak();
    public abstract void performAction();
    @Override
    public String toString() {
        return "Name: " + name + "age: " + age + "gender: " + gender;
    }
}

class Avenger extends Individual {
    private String power;
    public Avenger() {
        super();
        this.power = "None";
    }
    public Avenger(String name, int age, String gender, String power) {
        super(name, age, gender);
        this.power = power;
    }
    @Override
    public void speak() {
        System.out.println("My name is " + name + " and I am an Avenger!");
    }
    @Override
    public void performAction() {
        System.out.println("This avenger is using their " + power + " superpower!");
    }
    @Override
    public String toString() {
        return "This Avenger's name is " + name + " and their power is " + power;
    }
}

class Civilian extends Individual {
    public Civilian() {
        super();
    }
    public Civilian(String name, int age, String gender) {
        super(name, age, gender);
    }
    @Override
    public void speak() {
        System.out.println("My name is " + name + " and I am a Civilian!");
    }
    @Override
    public void performAction() {
        System.out.println("This civilian is performing action using tools at hand!");
    }
    @Override
    public String toString() {
        return "This Civilian's name is " + name + " and they are " + age + " years old";
    }
}

public class Main {
    public static void main(String[] args) {
        Avenger i = new Avenger("Ironman", 41, "Male", "superior technology");
        Civilian k = new Civilian("Lisa", 25, "Female");
        System.out.println(i);
        i.speak();
        i.performAction();
        System.out.println("\n\n" + k);
        k.speak();
        k.performAction();
    }
}
