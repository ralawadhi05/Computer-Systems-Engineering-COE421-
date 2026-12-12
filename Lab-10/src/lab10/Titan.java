package lab10;
import java.util.Random;
public class Titan implements ErenObserver {
    private String name;
    private UI ui;
    private Random rand = new Random();
    public Titan(String name, UI ui, Eren eren) {
        this.name = name;
        this.ui = ui;
        eren.addObserver(this);
    }
    @Override
    public void update(int energy) {
        if (rand.nextBoolean()) {
            ui.showMessage(name + " attacks Eren!");
        }
        if (energy > 40) {
            ui.showMessage(name + ": Now we got problems, and I don't think we can solve 'em");
        }
    }
}
