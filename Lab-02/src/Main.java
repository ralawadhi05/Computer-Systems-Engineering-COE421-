import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name, astronaut: ");
        String name = scanner.nextLine();
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        System.out.print("Enter fuel level in percentage: ");
        double fuelLevel = scanner.nextDouble();
        System.out.print("How many space facts do you want to enter? ");
        int number_facts = scanner.nextInt();
        scanner.nextLine();
        for (int i = 1; i <= number_facts; i++) {
            System.out.print("Enter a space fact #" + i + ": ");
            String facts = scanner.nextLine();
            System.out.println("You entered: " + facts);
        }
        System.out.print("Are you ready for launch? (true/false): ");
        boolean isReady = scanner.nextBoolean();
        System.out.println();
        if (isReady) {
            System.out.println("Mission Control: All systems go!");
            System.out.println("Astronaut " + name + " (Age: " + age + ") is ready for launch.");
            System.out.println("Fuel level at " + fuelLevel + "%.");
            System.out.println("3... 2... 1... Liftoff!");
        } else {
            System.out.println("Mission Control: Launch aborted.");
            System.out.println("Astronaut " + name + " is not ready for launch.");
        }
        scanner.close();
    }
}
