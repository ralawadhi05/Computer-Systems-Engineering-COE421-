package lab8;
import java.util.Random;

public class Magician implements Runnable {
    private Vault vault;
    private String name;
    private Thread t;
    private Random r = new Random();

    public Magician(Vault vault, String name) {
        this.vault = vault;
        this.name = name;
        t = new Thread(this);
        t.start();
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            int amount = r.nextInt(1000) + 1;
            vault.steal(name, amount);
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                System.out.println(name + " interrupted.");
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
