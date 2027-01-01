package shittymon;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

//main menu window
public class Menu extends JFrame {
    private CreatureCatalog catalog;
    public Menu(CreatureCatalog catalog) {
        this.catalog=catalog;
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
            List<Creature> roster = catalog.getCatalog();
            Collections.shuffle(roster);

            Creature p1 = roster.get(0);
            Creature p2 = roster.get(1);

            Battle battle = new SingleBattle(p1, p2);
            new GameWindow(battle, catalog).setVisible(true);
            dispose();

        });

        customBattleBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Custom Battle — soon!"));
        newCreatureBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "New Creature — soon!"));
        creditsBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Shittymon: made by : Francisco, Natalia and Theresa."));

        panel.add(title);
        panel.add(randomBattleBtn);
        panel.add(customBattleBtn);
        panel.add(newCreatureBtn);
        panel.add(creditsBtn);

        add(panel);
    }

    public static ArrayList<Creature> createRoster() {
        ArrayList<Creature> roster = new ArrayList<>();

        Move[] fireMoves1 = {
                new DamageMove("Flame Lash", "Fire", 15, 55),
                new DamageMove("Ember Spark", "Fire", 20, 45),
                new DamageMove("Inferno Burst", "Fire", 5, 85),
                new DamageMove("Quick Jab", "Fire", 25, 35)
        };
        Move[] fireMoves2 = {
                new DamageMove("Fire Spin", "Fire", 15, 50),
                new DamageMove("Heat Wave", "Fire", 10, 70),
                new DamageMove("Spark Tap", "Fire", 25, 40),
                new DamageMove("Blaze Rush", "Fire", 10, 65)
        };
        Move[] waterMoves1 = {
                new DamageMove("Aqua Jet", "Water", 20, 45),
                new DamageMove("Tide Pulse", "Water", 15, 60),
                new DamageMove("Hydro Crash", "Water", 5, 85),
                new DamageMove("Splash Hit", "Water", 25, 35)
        };
        Move[] waterMoves2 = {
                new DamageMove("Bubble Beam", "Water", 15, 55),
                new DamageMove("Torrent", "Water", 10, 70),
                new DamageMove("Spray", "Water", 25, 40),
                new DamageMove("Wave Slam", "Water", 10, 65)
        };
        Move[] crystalMoves1 = {
                new DamageMove("Shard Cut", "Crystal", 20, 45),
                new DamageMove("Prism Burst", "Crystal", 10, 70),
                new DamageMove("Glass Edge", "Crystal", 15, 55),
                new DamageMove("Focus Strike", "Crystal", 10, 80)
        };
        Move[] crystalMoves2 = {
                new DamageMove("Facet Beam", "Crystal", 15, 60),
                new DamageMove("Mirror Hit", "Crystal", 20, 45),
                new DamageMove("Crystal Nova", "Crystal", 5, 85),
                new DamageMove("Splinter", "Crystal", 25, 35)
        };


        roster.add(new Creature("Pyro Boy", "1", "Fire", 50, 5, 12, 2, 10, 2, 10, 2, fireMoves1, "sprites/fire_1.png"));
        roster.add(new Creature("Ember Girl", "2", "Fire", 50, 5, 12, 2, 10, 2, 10, 2, fireMoves2, "sprites/fire_2.png"));
        roster.add(new Creature("Aqua Girl", "3", "Water", 50, 5, 12, 2, 10, 2, 10, 2, waterMoves1, "sprites/water_1.png"));
        roster.add(new Creature("Tide Boy", "4", "Water", 50, 5, 12, 2, 10, 2, 10, 2, waterMoves2, "sprites/water_2.png"));
        roster.add(new Creature("Glass Boy", "5", "Crystal", 50, 5, 12, 2, 10, 2, 10, 2, crystalMoves1, "sprites/glass_1.png"));
        roster.add(new Creature("Prism Girl", "6", "Crystal", 50, 5, 12, 2, 10, 2, 10, 2, crystalMoves2, "sprites/glass_2.png"));

        return roster;
    }
}
