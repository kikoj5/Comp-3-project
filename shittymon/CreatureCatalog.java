package shittymon;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class CreatureCatalog {
    private ArrayList<Creature> catalog = new ArrayList<>();


    public void addCreature(Creature creature) { //adds a creature to catalog
        //check if creature ID is already there
        for (int i = 0; i < catalog.size(); i++) {
            if (creature.getId().equals(catalog.get(i).getId())) {
                throw new IllegalArgumentException("There is a creature with this id saved.");
            }
        }
        catalog.add(creature);
    }

    public ArrayList<Creature> getCatalog() {
        return new ArrayList<>(catalog);
        //we make a copy so other classes don't mess with the catalog itself
    }

    public ArrayList<String> creatureToLines(Creature creature) {
        //converts a creature into storable text lines
        ArrayList<String> lines = new ArrayList<>();
        //creature attributes
        lines.add("CREATURE");
        lines.add(creature.getName());
        lines.add(creature.getId());
        lines.add(creature.getType());
        lines.add(String.valueOf(creature.getLevel()));
        lines.add(String.valueOf(creature.getHp()));
        lines.add(String.valueOf(creature.getHpGrowth()));
        lines.add(String.valueOf(creature.getAtk()));
        lines.add(String.valueOf(creature.getAtkGrowth()));
        lines.add(String.valueOf(creature.getDef()));
        lines.add(String.valueOf(creature.getDefGrowth()));
        lines.add(String.valueOf(creature.getSpd()));
        lines.add(String.valueOf(creature.getSpdGrowth()));
        if (creature.getSpritePath() != null) {
            lines.add(creature.getSpritePath());
        } else {
            throw new IllegalArgumentException("Invalid sprite path");
        }
        //moves
        for (int i = 0; i < 4; i++) {
            if (creature.getMoves()[i] instanceof DamageMove) {
                lines.add("DAMAGE");
                lines.add(creature.getMoves()[i].getMove_name());
                lines.add(String.valueOf(creature.getMoves()[i].getMaxpp()));
                lines.add(((DamageMove) creature.getMoves()[i]).getType());
                lines.add(String.valueOf(((DamageMove) creature.getMoves()[i]).getPower()));
            } else if (creature.getMoves()[i] instanceof HealingMove) {
                lines.add("HEALING");
                lines.add(creature.getMoves()[i].getMove_name());
                lines.add(String.valueOf(creature.getMoves()[i].getMaxpp()));
                lines.add(String.valueOf(((HealingMove) creature.getMoves()[i]).getHealAmount()));

            } else if (creature.getMoves()[i] instanceof StatusMove) {
                StatusEffect effect = ((StatusMove) creature.getMoves()[i]).getEffect();
                lines.add("STATUS");
                lines.add(creature.getMoves()[i].getMove_name());
                lines.add(String.valueOf(creature.getMoves()[i].getMaxpp()));
                // saves only known status effects (locked)
                if (effect.equals(StatusEffect.POISON)) {
                    lines.add("POISON");
                } else if (effect.equals(StatusEffect.PARALYSIS)) {
                    lines.add("PARALYSIS");
                } else if (effect.equals(StatusEffect.WEAKEN)) {
                    lines.add("WEAKEN");
                } else {
                    throw new IllegalArgumentException("Invalid status effect");
                }
            } else {
                throw new IllegalArgumentException("Invalid move type");
            }
        }
        lines.add("END CREATURE");
        return lines;


    }

    public ArrayList<String> catalogToLines() {
        //converts every creature in the catalogue into one big list of text lines.
        ArrayList<String> lines = new ArrayList<>();
        for (int i = 0; i < catalog.size(); i++) {
            lines.addAll(creatureToLines(catalog.get(i)));
        }
        return lines;
    }

    public void save() { //saves the catalog to the .txt
        writeLines("creatures.txt", catalogToLines());
    }

    public static void writeLines(String fileName, ArrayList<String> lines) {
        //Writes each line of the list to the file, one per line.
        //If the file already exists, its old content is replaced.
        //from guidelines document
        try {
            PrintWriter writer = new PrintWriter(fileName);
            for (int i = 0; i < lines.size(); i++) {
                writer.println(lines.get(i));
            }
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not write " + fileName + ": " + e.getMessage());
        }
    }

    public static ArrayList<String> readLines(String fileName) {
        //Reads the file and returns its lines.
        // Returns an empty list if the file can't be opened.
        //from guidelines document
        ArrayList<String> lines = new ArrayList<String>();
        try {
            Scanner reader = new Scanner(new File(fileName));
            while (reader.hasNextLine()) {
                lines.add(reader.nextLine());
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not read " + fileName + ": " + e.getMessage());
        }
        return lines;
    }

    public void load() { //loads the creature info
        ArrayList<String> lines = readLines("creatures.txt");
        if (lines.isEmpty()) {
            return;
        }
        catalog.clear(); //prevents duplicated creatures.
        try {


            for (int i = 0; i < lines.size(); ) {
                if (!lines.get(i).equals("CREATURE")) {
                    throw new IllegalArgumentException("Invalid Save.");
                }
                i++;
                String name = lines.get(i);
                i++;
                String id = lines.get(i);
                i++;
                String type = lines.get(i);
                i++;
                int level = Integer.parseInt(lines.get(i));
                i++;
                int hp = Integer.parseInt(lines.get(i));
                i++;
                int hpGrowth = Integer.parseInt(lines.get(i));
                i++;
                int atk = Integer.parseInt(lines.get(i));
                i++;
                int atkGrowth = Integer.parseInt(lines.get(i));
                i++;
                int def = Integer.parseInt(lines.get(i));
                i++;
                int defGrowth = Integer.parseInt(lines.get(i));
                i++;
                int spd = Integer.parseInt(lines.get(i));
                i++;
                int spdGrowth = Integer.parseInt(lines.get(i));
                i++;
                String spritePath = lines.get(i);
                i++;
                Move[] moves = new Move[4];
                for (int j = 0; j < 4; j++) {
                    String move_type = lines.get(i);
                    i++;
                    String move_name = lines.get(i);
                    i++;
                    int maxPp = Integer.parseInt(lines.get(i));
                    i++;
                    if (move_type.equals("DAMAGE")) {
                        String damage_type = lines.get(i);
                        i++;
                        int power = Integer.parseInt(lines.get(i));
                        i++;
                        moves[j] = new DamageMove(move_name, damage_type, maxPp, power);
                    } else if (move_type.equals("HEALING")) {
                        int healAmount = Integer.parseInt(lines.get(i));
                        i++;
                        moves[j] = new HealingMove(move_name, healAmount, maxPp);
                    } else if (move_type.equals("STATUS")) {
                        String effect = lines.get(i);
                        i++;
                        StatusEffect statusEffect;
                        if (effect.equals("POISON")) {
                            statusEffect = StatusEffect.POISON;
                        } else if (effect.equals("PARALYSIS")) {
                            statusEffect = StatusEffect.PARALYSIS;
                        } else if (effect.equals("WEAKEN")) {
                            statusEffect = StatusEffect.WEAKEN;
                        } else {
                            throw new IllegalArgumentException("invalid status effect");
                        }
                        moves[j] = new StatusMove(move_name, statusEffect, maxPp);
                    } else {
                        throw new IllegalArgumentException("Invalid move type");
                    }
                }
                if (lines.get(i).equals("END CREATURE")) {
                    i++;
                    Creature creature = new Creature(name, id, type, hp, hpGrowth, atk, atkGrowth, def, defGrowth, spd, spdGrowth, moves, spritePath);
                    creature.setLevel(level);
                    addCreature(creature);
                } else {
                    throw new IllegalArgumentException("Invalid Save");


                }
            }
        } catch (IndexOutOfBoundsException | NumberFormatException e){ //if the save dosent have the exepected line, ie: dosent follow the save format.
            // index is for too little lines, number format for letters in number spaces
            throw new IllegalArgumentException("Invalid Save");
        }
    }


    //Create the catalog with 6 creatures, if the catalog is empty
    public void seedDefaultCreatures() {
        if (!catalog.isEmpty()) {
            return;
        }
        addCreature(new Creature(
                "Cinderpaws", "fire_01", "Fire",
                95, 10, 62, 6, 48, 4, 60, 5,
                new Move[]{
                        new DamageMove("Ember Flick", "Fire", 15, 40),
                        new DamageMove("Ash Jab", "Fire", 20, 30),
                        new StatusMove("Smoke Hex", StatusEffect.WEAKEN, 10),
                        new HealingMove("Warm Nap", 25, 10)
                },
                "sprites/fire_1.png"
        ));
        addCreature(new Creature(
                "Scorchling", "fire_02", "Fire",
                105, 11, 58, 5, 52, 5, 55, 4,
                new Move[]{
                        new DamageMove("Flame Spit", "Fire", 15, 45),
                        new StatusMove("Cinder Bite", StatusEffect.POISON, 10),
                        new DamageMove("Spark Dash", "Fire", 20, 30),
                        new HealingMove("Glow Rest", 20, 10)
                },
                "sprites/fire_2.png"
        ));
        addCreature(new Creature(
                "Puddlefin", "water_01", "Water",
                100, 10, 55, 5, 55, 5, 58, 5,
                new Move[]{
                        new DamageMove("Splash Jet", "Water", 15, 42),
                        new DamageMove("Tide Tap", "Water", 20, 30),
                        new StatusMove("Static Ripple", StatusEffect.PARALYSIS, 10),
                        new HealingMove("Mist Sip", 25, 10)
                },
                "sprites/water_1.png"
        ));
        addCreature(new Creature(
                "Brineblob", "water_02", "Water",
                112, 12, 52, 5, 60, 6, 46, 4,
                new Move[]{
                        new DamageMove("Foam Slam", "Water", 15, 40),
                        new StatusMove("Brine Rot", StatusEffect.POISON, 10),
                        new DamageMove("Drizzle Kick", "Water", 20, 32),
                        new HealingMove("Bubble Mend", 30, 8)
                },
                "sprites/water_2.png"
        ));
        addCreature(new Creature(
                "Mossling", "crystal_01", "Crystal",
                102, 10, 56, 5, 56, 5, 54, 5,
                new Move[]{
                        new DamageMove("Leaf Toss", "Crystal", 15, 42),
                        new DamageMove("Vine Whip", "Crystal", 20, 32),
                        new StatusMove("Spore Fog", StatusEffect.PARALYSIS, 10),
                        new HealingMove("Photosynth", 28, 10)
                },
                "sprites/glass_1.png"
        ));
        addCreature(new Creature(
                "Briarhog", "crystal_02", "Crystal",
                110, 11, 60, 6, 54, 5, 50, 4,
                new Move[]{
                        new DamageMove("Thorn Ram", "Crystal", 15, 46),
                        new StatusMove("Sap Drain", StatusEffect.WEAKEN, 10),
                        new DamageMove("Root Poke", "Crystal", 20, 30),
                        new HealingMove("Moss Curl", 24, 10)
                },
                "sprites/glass_2.png"
        ));
    }

}
