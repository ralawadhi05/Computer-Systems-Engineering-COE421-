package lab8;

// Portfolio demonstration entry point, added to exercise the lab classes.
public class PortfolioDemo {
    public static void main(String[] args) {
        Vault vault = new Vault();
        for (int i = 1; i <= 4; i++) {
            new Magician(vault, "Worker " + i);
        }
    }
}
