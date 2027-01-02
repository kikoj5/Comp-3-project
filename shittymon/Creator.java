package shittymon;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;

public class Creator extends JDialog {
    //the creature creator
    private File selectedSprite;
    public Creator(Menu menu, CreatureCatalog catalog) {
        setTitle("Create a Creature");
        setSize(600, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(menu);


        //tabs to organize it better and make it easier to navigate
        JTabbedPane tabs = new JTabbedPane();

        //Details tab
        JPanel detailsPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        JLabel nameLabel = new JLabel("Creature name:");
        JTextField nameField = new JTextField();

        JLabel typeLabel = new JLabel("Creature type:");
        String[] types = {"Fire", "Water", "Crystal"};
        JComboBox<String> typeBox = new JComboBox<>(types);

        detailsPanel.add(nameLabel);
        detailsPanel.add(nameField);
        detailsPanel.add(typeLabel);
        detailsPanel.add(typeBox);

        //Stats tab
        JPanel statsPanel= new JPanel(new GridLayout(5,3,10,10));
        JLabel statHeader = new JLabel("Stat");
        JLabel baseHeader = new JLabel("Base");
        JLabel growthHeader = new JLabel("Growth");
        JLabel hpLabel = new JLabel("HP");
        JTextField hpBaseField= new JTextField();
        JTextField hpGrowthField= new JTextField();
        JLabel atkLabel = new JLabel("ATK");
        JTextField atkBaseField= new JTextField();
        JTextField atkGrowthField= new JTextField();
        JLabel defLabel = new JLabel("DEF");
        JTextField defBaseField= new JTextField();
        JTextField defGrowthField= new JTextField();
        JLabel spdLabel = new JLabel("SPD");
        JTextField spdBaseField= new JTextField();
        JTextField spdGrowthField= new JTextField();
        //adds left to right, top to bottom
        statsPanel.add(statHeader);
        statsPanel.add(baseHeader);
        statsPanel.add(growthHeader);
        statsPanel.add(hpLabel);
        statsPanel.add(hpBaseField);
        statsPanel.add(hpGrowthField);
        statsPanel.add(atkLabel);
        statsPanel.add(atkBaseField);
        statsPanel.add(atkGrowthField);
        statsPanel.add(defLabel);
        statsPanel.add(defBaseField);
        statsPanel.add(defGrowthField);
        statsPanel.add(spdLabel);
        statsPanel.add(spdBaseField);
        statsPanel.add(spdGrowthField);

        //moves tab
        JPanel movesPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        String[] moveTypes = {"Damage", "Healing", "Status"}; //types of moves.
        String[] statusEffects = {"Poison", "Paralysis", "Weaken"}; //types of effects.
        JPanel move1Panel = new JPanel(); //one panel per move
        move1Panel.add(new JLabel("Move name:"));
        JTextField move1NameField = new JTextField(10);
        move1Panel.add(move1NameField);
        //name, type and pp in that order
        move1Panel.add(new JLabel("Move type:"));
        JComboBox<String> move1TypeBox = new JComboBox<>(moveTypes);
        move1Panel.add(move1TypeBox);
        move1Panel.add(new JLabel("PP"));
        JTextField move1PPField = new JTextField(10);
        move1Panel.add(move1PPField);
        //for details based on type
        JPanel move1DetailsPanel = new JPanel();
        move1Panel.add(move1DetailsPanel);
        move1TypeBox.addActionListener(e -> {
            String selectedType = (String) move1TypeBox.getSelectedItem();
            if (selectedType == null) return;
            //checks the type box
            move1DetailsPanel.removeAll();
            if (selectedType.equals("Damage")) {
                JLabel damageTypeLabel = new JLabel("Damage type:");
                String[] damageTypes = {"Fire", "Water", "Crystal"};
                JComboBox<String> damageTypeBox = new JComboBox<>(damageTypes);

                JLabel powerLabel = new JLabel("Power:");
                JTextField powerField = new JTextField(5);

                move1DetailsPanel.add(damageTypeLabel);
                move1DetailsPanel.add(damageTypeBox);
                move1DetailsPanel.add(powerLabel);
                move1DetailsPanel.add(powerField);
            } else if (selectedType.equals("Healing")) {
                JLabel healLabel = new JLabel("Heal Amount:");
                JTextField healField = new JTextField(5);
                move1DetailsPanel.add(healLabel);
                move1DetailsPanel.add(healField);
            } else if (selectedType.equals("Status")) {
                JLabel statusLabel = new JLabel("Status effect:");
                //players pick from effects available
                JComboBox<String> statusBox = new JComboBox<>(statusEffects);
                move1DetailsPanel.add(statusLabel);
                move1DetailsPanel.add(statusBox);
            }
            move1DetailsPanel.revalidate();
            move1DetailsPanel.repaint();
        });
        move1TypeBox.setSelectedIndex(-1);
        move1TypeBox.setSelectedIndex(0);



        //move 2
        JPanel move2Panel = new JPanel();
        move2Panel.add(new JLabel("Move name:"));
        JTextField move2NameField = new JTextField(10);
        move2Panel.add(move2NameField);
        move2Panel.add(new JLabel("Move type:"));
        JComboBox<String> move2TypeBox = new JComboBox<>(moveTypes);
        move2Panel.add(move2TypeBox);
        move2Panel.add(new JLabel("PP"));
        JTextField move2PPField = new JTextField(10);
        move2Panel.add(move2PPField);
        JPanel move2DetailsPanel = new JPanel();
        move2Panel.add(move2DetailsPanel);
        move2TypeBox.addActionListener(e -> {
            String selectedType = (String) move2TypeBox.getSelectedItem();
            if (selectedType == null) return;
            //checks the type box
            move2DetailsPanel.removeAll();
            if (selectedType.equals("Damage")) {
                JLabel damageTypeLabel = new JLabel("Damage type:");
                String[] damageTypes = {"Fire", "Water", "Crystal"};
                JComboBox<String> damageTypeBox = new JComboBox<>(damageTypes);

                JLabel powerLabel = new JLabel("Power:");
                JTextField powerField = new JTextField(5);

                move2DetailsPanel.add(damageTypeLabel);
                move2DetailsPanel.add(damageTypeBox);
                move2DetailsPanel.add(powerLabel);
                move2DetailsPanel.add(powerField);
            } else if (selectedType.equals("Healing")) {
                JLabel healLabel = new JLabel("Heal Amount:");
                JTextField healField = new JTextField(5);
                move2DetailsPanel.add(healLabel);
                move2DetailsPanel.add(healField);
            } else if (selectedType.equals("Status")) {
                JLabel statusLabel = new JLabel("Status effect:");
                //players pick from effects available
                JComboBox<String> statusBox = new JComboBox<>(statusEffects);
                move2DetailsPanel.add(statusLabel);
                move2DetailsPanel.add(statusBox);
            }
            move2DetailsPanel.revalidate();
            move2DetailsPanel.repaint();
        });
        move2TypeBox.setSelectedIndex(-1);
        move2TypeBox.setSelectedIndex(0);
        //move 3
        JPanel move3Panel = new JPanel();
        move3Panel.add(new JLabel("Move name:"));
        JTextField move3NameField = new JTextField(10);
        move3Panel.add(move3NameField);
        move3Panel.add(new JLabel("Move type:"));
        JComboBox<String> move3TypeBox = new JComboBox<>(moveTypes);
        move3Panel.add(move3TypeBox);
        move3Panel.add(new JLabel("PP"));
        JTextField move3PPField = new JTextField(10);
        move3Panel.add(move3PPField);
        JPanel move3DetailsPanel = new JPanel();
        move3Panel.add(move3DetailsPanel);
        move3TypeBox.addActionListener(e -> {
            String selectedType = (String) move3TypeBox.getSelectedItem();
            if (selectedType == null) return;
            //checks the type box
            move3DetailsPanel.removeAll();
            if (selectedType.equals("Damage")) {
                JLabel damageTypeLabel = new JLabel("Damage type:");
                String[] damageTypes = {"Fire", "Water", "Crystal"};
                JComboBox<String> damageTypeBox = new JComboBox<>(damageTypes);

                JLabel powerLabel = new JLabel("Power:");
                JTextField powerField = new JTextField(5);

                move3DetailsPanel.add(damageTypeLabel);
                move3DetailsPanel.add(damageTypeBox);
                move3DetailsPanel.add(powerLabel);
                move3DetailsPanel.add(powerField);
            } else if (selectedType.equals("Healing")) {
                JLabel healLabel = new JLabel("Heal Amount:");
                JTextField healField = new JTextField(5);
                move3DetailsPanel.add(healLabel);
                move3DetailsPanel.add(healField);
            } else if (selectedType.equals("Status")) {
                JLabel statusLabel = new JLabel("Status effect:");
                //players pick from effects available
                JComboBox<String> statusBox = new JComboBox<>(statusEffects);
                move3DetailsPanel.add(statusLabel);
                move3DetailsPanel.add(statusBox);
            }
            move3DetailsPanel.revalidate();
            move3DetailsPanel.repaint();
        });
        move3TypeBox.setSelectedIndex(-1);
        move3TypeBox.setSelectedIndex(0);
        //move 4
        JPanel move4Panel = new JPanel();
        move4Panel.add(new JLabel("Move name:"));
        JTextField move4NameField = new JTextField(10);
        move4Panel.add(move4NameField);
        move4Panel.add(new JLabel("Move type:"));
        JComboBox<String> move4TypeBox = new JComboBox<>(moveTypes);
        move4Panel.add(move4TypeBox);
        move4Panel.add(new JLabel("PP"));
        JTextField move4PPField = new JTextField(10);
        move4Panel.add(move4PPField);
        JPanel move4DetailsPanel = new JPanel();
        move4Panel.add(move4DetailsPanel);
        move4TypeBox.addActionListener(e -> {
            String selectedType = (String) move4TypeBox.getSelectedItem();
            if (selectedType == null) return;
            //checks the type box
            move4DetailsPanel.removeAll();
            if (selectedType.equals("Damage")) {
                JLabel damageTypeLabel = new JLabel("Damage type:");
                String[] damageTypes = {"Fire", "Water", "Crystal"};
                JComboBox<String> damageTypeBox = new JComboBox<>(damageTypes);

                JLabel powerLabel = new JLabel("Power:");
                JTextField powerField = new JTextField(5);

                move4DetailsPanel.add(damageTypeLabel);
                move4DetailsPanel.add(damageTypeBox);
                move4DetailsPanel.add(powerLabel);
                move4DetailsPanel.add(powerField);
            } else if (selectedType.equals("Healing")) {
                JLabel healLabel = new JLabel("Heal Amount:");
                JTextField healField = new JTextField(5);
                move4DetailsPanel.add(healLabel);
                move4DetailsPanel.add(healField);
            } else if (selectedType.equals("Status")) {
                JLabel statusLabel = new JLabel("Status effect:");
                //players pick from effects available
                JComboBox<String> statusBox = new JComboBox<>(statusEffects);
                move4DetailsPanel.add(statusLabel);
                move4DetailsPanel.add(statusBox);
            }
            move4DetailsPanel.revalidate();
            move4DetailsPanel.repaint();
        });
        move4TypeBox.setSelectedIndex(-1);
        move4TypeBox.setSelectedIndex(0);

        movesPanel.add(move1Panel);
        movesPanel.add(move2Panel);
        movesPanel.add(move3Panel);
        movesPanel.add(move4Panel);

        //sprite tab
        JPanel spritePanel = new JPanel();
        JLabel spriteLabel = new JLabel("No sprite selected");
        JButton chooseSpriteBtn = new JButton("Choose Image");
        spritePanel.add(chooseSpriteBtn);
        spritePanel.add(spriteLabel);
        //allows user to pick its image
        chooseSpriteBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            FileNameExtensionFilter filter =
                    new FileNameExtensionFilter("Image files", "png", "jpg", "jpeg");
            fileChooser.setFileFilter(filter);
            //only allows PNG JPG JPEG
            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                spriteLabel.setText(selectedFile.getName());;
                selectedSprite = selectedFile;
            }
        });

        //add tabs to panel
        tabs.addTab("Details", detailsPanel);
        tabs.addTab("Stats", statsPanel);
        tabs.addTab("Moves", movesPanel);
        tabs.addTab("Sprite", spritePanel);

        JButton createBtn = new JButton("Create");
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(createBtn);

        add(tabs, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }




}
