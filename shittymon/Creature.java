package shittymon;

import java.util.ArrayList;

public class Creature {
    private String name;
    private String id;
    private String type;
    private int hp;
    private int currrenthp;
    private int atk;
    private int def;
    private int spd;
    private int level;
    private int growth; // how much will stats grow on level up (same for all stats for now)
    private Move[] moves;
    private ArrayList<StatusEffect> statuses = new ArrayList<StatusEffect>();
    private ArrayList<Integer> turnsLeft = new ArrayList<Integer>(); // same order as statuses

    public int getCurrrenthp() {
        return currrenthp;
    }

    public void setCurrrenthp(int currrenthp) {
        this.currrenthp = currrenthp;
    }

    public Move[] getMoves() {
        return moves;
    }

    public int getLevel() {
        return level;
    }

    public int getSpd() {
        return spd;
    }

    public int getDef() {
        return def;
    }

    public int getAtk() {
        return atk;
    }

    public int getHp() {
        return hp;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public Creature (String name, String id, String type, int hp, int atk, int def, int spd, int growth, Move[] moves ){
        this.name=name;
        this.id=id;
        this.type=type;
        this.hp=hp;
        this.currrenthp=hp;
        this.atk=atk;
        this.def=def;
        this.spd=spd;
        this.level=1;
        this.moves=moves;
        this.growth=growth;
    }

    public void levelUp(){
        level++;
        atk= atk+growth*level;
        def= def+growth*level;
        spd= spd+growth*level;
        hp= hp+growth*level;
        System.out.println(name+" has leveled up to level "+level+"!");
    }

    public int heal(int healAmount) {
        if (healAmount <= 0) {
            return 0; // no negative healing
        }
        int healed = Math.min(healAmount, hp - currrenthp); // can't go above max hp
        currrenthp += healed;
        return healed;
    }

    // getting the same status again just resets it to 3 turns
    public void addStatus(StatusEffect effect) {
        int position = statuses.indexOf(effect);
        if (position == -1) {
            statuses.add(effect);
            turnsLeft.add(3);
        } else {
            turnsLeft.set(position, 3);
        }
    }
}
