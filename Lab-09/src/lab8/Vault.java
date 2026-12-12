package lab8;

public class Vault {
    private int balance;

    public Vault() {
        balance = 10000;
        System.out.println("Vault has been created with starting balance = $" + balance);
    }

    public synchronized void steal(String name, int amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println(name + " stole $" + amount
                + ", remaining balance: $" + balance);
        } else {
            System.out.println(name + " tried to steal $" + amount
                + ", insufficient funds.");
        }
    }
}
