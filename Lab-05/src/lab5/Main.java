package lab5;
abstract class Individual {
    protected String name;
    protected int age;
    protected String gender;
    public Individual() { this.name = "Unknown"; this.age = 0; this.gender = "Unknown"; }
    public Individual(String name, int age, String gender) {
        this.name = name; this.age = age; this.gender = gender;
    }
    public abstract void speak();
    public abstract void performAction();
    @Override public String toString() {
        return "Name: " + name + " age: " + age + " gender: " + gender;
    }
}
class Avenger extends Individual {
    protected String power;
    public Avenger() { super(); this.power = "None"; }
    public Avenger(String name, int age, String gender, String power) {
        super(name, age, gender); this.power = power;
    }
    @Override public void speak() { System.out.println("My name is " + name + " and I am an Avenger!"); }
    @Override public void performAction() { System.out.println("This avenger is using their " + power + " superpower!"); }
    @Override public String toString() { return "This Avenger's name is " + name + " and their power is " + power; }
}
interface SuperStrong { void displayStrength(); }
interface MysticallyPowered { void summonPowers(); }
interface TechnologicallyAdvanced { void deployTech(); }
interface HighlyAgile { void displayAgility(); }
class IronMan extends Avenger implements TechnologicallyAdvanced {
    public IronMan(String name, int age, String gender, String power) { super(name, age, gender, power); }
    @Override public void deployTech() { System.out.println("IronMan is deploying the Mark XLVII!"); }
}
class Hulk extends Avenger implements SuperStrong {
    public Hulk(String name, int age, String gender, String power) { super(name, age, gender, power); }
    @Override public void displayStrength() { System.out.println("Hulk is displaying strength - SUPER SMASH!"); }
}
class Thor extends Avenger implements MysticallyPowered, SuperStrong {
    public Thor(String name, int age, String gender, String power) { super(name, age, gender, power); }
    @Override public void summonPowers() { System.out.println("Thor summons Mjolnir using his mystical powers!"); }
    @Override public void displayStrength() { System.out.println("Thor is displaying his strength by moving the position of Asgard in the universe!"); }
}
class BlackWidow extends Avenger implements HighlyAgile {
    public BlackWidow(String name, int age, String gender, String power) { super(name, age, gender, power); }
    @Override public void displayAgility() { System.out.println("Black Widow is displaying her agility by running up a tower!"); }
}
public class Main {
    public static void main(String[] args) {
        IronMan i = new IronMan("Tony Stark", 41, "Male", "superior technology");
        Hulk h = new Hulk("Bruce Banner", 32, "Male", "super strength");
        Thor t = new Thor("Thor", 982, "Male", "mysical powers");
        BlackWidow w = new BlackWidow("Natasha Romanoff", 28, "Female", "super agility");
        i.deployTech();
        System.out.println();
        h.displayStrength();
        System.out.println();
        t.summonPowers();
        System.out.println();
        t.displayStrength();
        System.out.println();
        w.displayAgility();
    }
}
