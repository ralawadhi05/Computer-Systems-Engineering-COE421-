package lab3part2;
import java.util.Scanner;
import java.util.ArrayList;
public class lab3p2 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the number of customers: ");
    int customers = input.nextInt();
    input.nextLine();
    ArrayList<Order> orders = new ArrayList<Order>();
    for (int i = 0; i < customers; i++) {
       System.out.print("\nPlease enter type of Customer "
             + (i + 1) + "'s coffee: ");
       String coffee = input.nextLine();
       System.out.print("How many cookies does Customer "
             + (i + 1) + " want: ");
       int cookies = input.nextInt();
       input.nextLine();
       Order order = new Order(coffee, cookies);
       orders.add(order);
    }
    System.out.println();
    for (int i = 0; i < orders.size(); i++) {
       System.out.println("Total bill for customer "
             + (i + 1) + ": $"
             + orders.get(i).calculateBill());
    }
    input.close();
  }
}
