package shittymon;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Open the menu window for the game
        SwingUtilities.invokeLater(() -> {
            new Menu().setVisible(true);
        });
    }
}
