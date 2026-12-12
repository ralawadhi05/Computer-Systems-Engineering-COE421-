package lab10;
import java.util.Random;
public class Friend implements ErenObserver {
    private String name;
    private UI ui;
    private Random rand = new Random();
    public Friend(String name, UI ui, Eren eren) {
        this.name = name;
        this.ui = ui;
        eren.addObserver(this);
    }
    @Override
    public void update(int energy) {
        if (rand.nextBoolean()) {
            ui.showMessage(name + ": Please be safe, Eren!");
        }
        if (energy < 20) {
            ui.showMessage(name + ": Rage, rage against the dying of the light!");
        }
    }
}
