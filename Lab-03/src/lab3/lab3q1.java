package lab3;
import java.util.Scanner;
public class lab3q1 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Please enter the number of customers: ");
    int customers = input.nextInt();
    input.nextLine();
    String[] coffee = new String[customers];
    int[] cookies = new int[customers];
    double[] bill = new double[customers];
    for (int i = 0; i < customers; i++) {
       System.out.print("\nPlease enter type of Customer "
               + (i + 1) + "'s coffee: ");
       coffee[i] = input.nextLine();
       System.out.print("How many cookies does Customer "
               + (i + 1) + " want: ");
       cookies[i] = input.nextInt();
       input.nextLine();
       bill[i] = 2.5 + (cookies[i] * 1.25);
    }
    System.out.println("\n===========XXXX===========");
    for (int i = 0; i < customers; i++) {
       System.out.println("Customer " + (i + 1)
               + " needs to pay $" + bill[i]);
    }
    input.close();
  }
}
