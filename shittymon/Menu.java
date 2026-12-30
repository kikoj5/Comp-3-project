package shittymon;

import javax.swing.*;
import java.awt.*;

//main menu window
public class Menu extends JFrame {
    public Menu() {
        setTitle("Shittymon");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center window on screen

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel title = new JLabel("Shittymon", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JButton randomBattleBtn = new JButton("Random Battle");
        JButton customBattleBtn = new JButton("Custom Battle");
        JButton newCreatureBtn = new JButton("New Creature");
        JButton creditsBtn = new JButton("Credits");

        // temporary placeholders
        randomBattleBtn.addActionListener(e -> {
            // Temporary placeholder moves until the 6-creature dataset is wired in
            Move[] moves1 = {
                    new DamageMove("Quick Jab", "Grass", 20, 40),
                    new DamageMove("Body Slam", "Grass", 15, 65),
                    new DamageMove("Ember Spark", "Fire", 15, 50),
                    new DamageMove("Focus Strike", "Grass", 10, 80)
            };

            Move[] moves2 = {
                    new DamageMove("Flame Lash", "Fire", 15, 55),
                    new DamageMove("Tackle", "Grass", 25, 40),
                    new DamageMove("Inferno Burst", "Fire", 5, 85),
                    new DamageMove("Tail Whip Hit", "Grass", 20, 45)
            };


            // 12-argument Creature constructor with id, growth rates, and 4 moves[span_0](start_span)[span_0](end_span)
            Creature p1 = new Creature("Testmon A", "1", "Grass", 50, 5, 12, 2, 10, 2, 10, 2, moves1,null);
                    Creature p2 = new Creature("Testmon B", "2", "Fire",   50, 5, 12, 2, 10, 2, 10, 2, moves2,null);

                    Battle battle = new SingleBattle(p1, p2);
            new GameWindow(battle).setVisible(true);
            dispose();
        });

        customBattleBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Custom Battle — soon!"));
        newCreatureBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "New Creature — soon!"));
        creditsBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Shittymon — team project"));

        panel.add(title);
        panel.add(randomBattleBtn);
        panel.add(customBattleBtn);
        panel.add(newCreatureBtn);
        panel.add(creditsBtn);

        add(panel);
    }
}
