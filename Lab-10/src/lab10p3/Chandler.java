package lab10p3;
import java.util.Random;
// Context class of the Strategy pattern.
public class Chandler {
    private Humor humor;
    private Random rand = new Random();
    public Chandler() {
        humor = new SarcasmHumor();
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    while (true) {
                        Thread.sleep(3000);
                        switchToHumor();
                        humor.makeJoke();
                    }
                } catch (InterruptedException e) {
                    System.out.println("Chandler is going to bed.");
                }
            }
        });
        t.start();
    }
    private void switchToHumor() {
        Humor[] techniques = {new SarcasmHumor(), new WitHumor(), new SelfDeprecationHumor()};
        humor = techniques[rand.nextInt(techniques.length)];
    }
    public void setHumor(Humor humor) {
        this.humor = humor;
    }
}
