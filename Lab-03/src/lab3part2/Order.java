package lab3part2;
public class Order {
  String coffee;
  int cookies;
  public Order(String coffee, int cookies) {
     this.coffee = coffee;
     this.cookies = cookies;
  }
  public double calculateBill() {
     return 2.5 + (cookies * 1.25);
  }
  @Override
  public String toString() {
     return coffee + " with " + cookies + " cookies";
  }
}
