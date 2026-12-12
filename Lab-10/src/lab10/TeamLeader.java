package lab10;
import java.util.Random;
public class TeamLeader implements ErenObserver {
    private String name;
    private int patience;
    private UI ui;
    public TeamLeader(String name, int patience, UI ui, Eren eren) {
        this.name = name;
        this.patience = patience;
        this.ui = ui;
        eren.addObserver(this);
    }
    @Override
    public void update(int energy) {
        if (patience <= 0) {
            return;
        }
        patience -= 5;
        if (patience == 10) {
            ui.showMessage(name + ": My patience is waning!");
        } else if (patience == 5) {
            ui.showMessage(name + ": Is this entertaining?");
        } else if (patience == 0) {
            ui.showMessage(name + ": Omae wa mou shindeiru");
        } else {
            ui.showMessage(name + ": Eren transformed again... (patience = " + patience + ")");
        }
    }
}
