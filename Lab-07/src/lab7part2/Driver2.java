package lab7part2;
import java.io.IOException;
public class Driver2 {
    public static void main(String[] args) throws IOException {
        Sherlock holmes = new Sherlock("Holmes", 22, "Scotland Yard", 22.3, 44.5);
        holmes.saveInfo();
        holmes.savePrim();
        holmes.loadInfo();
        System.out.println();
        holmes.loadPrim();
    }
}
