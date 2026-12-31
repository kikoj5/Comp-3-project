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
            if (creature.getMove(i) instanceof DamageMove) {
                lines.add("DAMAGE");
                lines.add(creature.getMove(i).getMove_name());
                lines.add(String.valueOf(creature.getMove(i).getMaxpp()));
                lines.add(((DamageMove) creature.getMove(i)).getType());
                lines.add(String.valueOf(((DamageMove) creature.getMove(i)).getPower()));
            } else if (creature.getMove(i) instanceof HealingMove) {
                lines.add("HEALING");
                lines.add(creature.getMove(i).getMove_name());
                lines.add(String.valueOf(creature.getMove(i).getMaxpp()));
                lines.add(String.valueOf(((HealingMove) creature.getMove(i)).getHealAmount()));

            } else if (creature.getMove(i) instanceof StatusMove) {
                lines.add("STATUS");
                lines.add(creature.getMove(i).getMove_name());
                lines.add(String.valueOf(creature.getMove(i).getMaxpp()));
                lines.add(((StatusMove) creature.getMove(i)).getEffect().getName());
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
        } catch (IndexOutOfBoundsException e){ //if the save dosent have the exepected line, ie: dosent follow the save format.
            throw new IllegalArgumentException("Invalid Save");
        }
    }
}
