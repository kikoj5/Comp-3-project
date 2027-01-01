package shittymon;

import javax.swing.SwingUtilities;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
        // Open the menu window for the game
        SwingUtilities.invokeLater(() -> {
            CreatureCatalog catalog = new CreatureCatalog();
            catalog.load();
            if (catalog.getCatalog().isEmpty()){ //loads defaults if catalog is empty
                ArrayList<Creature> roster =Menu.createRoster();
                for (int i = 0; i < roster.size(); i++) {
                    catalog.addCreature(roster.get(i));
                }
                catalog.save();
            }
            new Menu(catalog).setVisible(true);
        });
    }
}
