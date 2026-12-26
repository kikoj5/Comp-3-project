package shittymon;

import java.util.ArrayList;

public class Creature {
    private final String name;
    private final String id;
    private final String type;
    private final int hp;
    private int currenthp;
    private final int hpGrowth;
    private final int atk;
    private int currentAtk;
    private final int atkGrowth;
    private final int def;
    private int currentDef;
    private final int defGrowth;
    private final int spd;
    private int currentSpd;
    private final int spdGrowth;
    private int level;
    private final Move[] moves;
    private ArrayList<StatusEffect> statuses = new ArrayList<StatusEffect>();
    private ArrayList<Integer> turnsLeft = new ArrayList<Integer>(); // same order as statuses

    public int getCurrenthp() {
        return currenthp;
    }

    public void setCurrenthp(int currenthp) {
        this.currenthp = currenthp;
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

    public int getCurrentAtk() {
        return currentAtk;
    }

    public int getCurrentSpd() {
        return currentSpd;
    }

    public int getCurrentDef() {
        return currentDef;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public Creature (String name, String id, String type, int hp,int hpGrowth, int atk,int atkGrowth,int def,int defGrowth, int spd,int spdGrowth,Move[] moves ){
        this.name=name;
        this.id=id;
        this.type=type;
        this.hp=hp;
        this.level=1;
        this.currenthp=hp;
        this.hpGrowth=hpGrowth;
        this.atk=atk;
        this.atkGrowth=atkGrowth;
        this.currentAtk = atk+atkGrowth*level;
        this.def=def;
        this.defGrowth=defGrowth;
        this.currentDef=def+defGrowth*level;
        this.spd=spd;
        this.spdGrowth=spdGrowth;
        this.currentSpd=spd+spdGrowth*level;

        if (moves==null ||moves.length != 4) {//creature must have 4 moves.
            throw new IllegalArgumentException("A creature must have exactly 4 moves");
        }
        for (int i=0;i<4;i++){
            if (moves[i]==null){
                throw new IllegalArgumentException("Invalid moves");
            }
        }
        this.moves=moves;

    }

    public void levelUp(){
        level++;
        currentAtk= atk+atkGrowth*level;
        currentDef= def+defGrowth*level;
        currentSpd= spd+spdGrowth*level;
        currenthp= hp+hpGrowth*level;
        System.out.println(name+" has leveled up to level "+level+"!");
    }

    public int heal(int healAmount) {
        if (healAmount <= 0) {
            return 0; // no negative healing
        }
        int healed = Math.min(healAmount, hp - currenthp); // can't go above max hp
        currenthp += healed;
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
