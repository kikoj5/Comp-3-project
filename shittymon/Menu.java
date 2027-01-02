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
                {
                    ArrayList<Creature> roster = catalog.getCatalog();

                    if (roster.size() < 2) {
                        JOptionPane.showMessageDialog(this, "You need at least two creatures!");
                        return;
                    }
                    JComboBox<Creature> playerChoice = new JComboBox<>(
                            roster.toArray(new Creature[0]));
                    JComboBox<Creature> enemyChoice = new JComboBox<>(
                            roster.toArray(new Creature[0]));
                    DefaultListCellRenderer renderer = new DefaultListCellRenderer() {
                        @Override
                        public Component getListCellRendererComponent(
                                JList<?> list, Object value, int index,
                                boolean isSelected, boolean cellHasFocus) {

                            super.getListCellRendererComponent(
                                    list, value, index, isSelected, cellHasFocus);

                            if (value instanceof Creature) {
                                setText(((Creature) value).getName());
                            }

                            return this;
                        }
                    };

                    playerChoice.setRenderer(renderer);
                    enemyChoice.setRenderer(renderer);

                    JPanel selectionPanel = new JPanel(new GridLayout(2, 2, 10, 10));
                    selectionPanel.add(new JLabel("Your creature:"));
                    selectionPanel.add(playerChoice);
                    selectionPanel.add(new JLabel("Enemy creature:"));
                    selectionPanel.add(enemyChoice);

                    int result = JOptionPane.showConfirmDialog(
                            this, selectionPanel, "Custom Battle",
                            JOptionPane.OK_CANCEL_OPTION,
                            JOptionPane.PLAIN_MESSAGE
                    );
                    if (result == JOptionPane.OK_OPTION) {
                        Creature player = (Creature) playerChoice.getSelectedItem();
                        Creature enemy = (Creature) enemyChoice.getSelectedItem();
                        if (player == enemy) {
                            JOptionPane.showMessageDialog(this,
                                    "Choose two different creatures!");
                            return;
                        }
                        Battle battle = new SingleBattle(player, enemy);
                        new GameWindow(battle, catalog).setVisible(true);
                        dispose();
                    }
                });
        newCreatureBtn.addActionListener(e ->{
            Creator creator= new Creator(this,catalog);
            creator.setVisible(true);
                }
                );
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
        //this is a roster for backup. it contains the 6 defualt creatures made by us.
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
