package shittymon;

public class Creature {
    private String name;
    private String id;
    private int hp;
    private int currrenthp;
    private int atk;
    private int def;
    private int spd;
    private int level;
    private int growth; // how much will stats grow on level up (same for all stats for now)
    private Move[] moves;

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

    public String getName() {
        return name;
    }

    public Creature (String name, String id, int hp, int atk, int def, int spd, int growth, Move[] moves ){
        this.name=name;
        this.id=id;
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

    public void heal(int healAmount) {
        if (currrenthp<hp) { //right now it is possible to overheal, but you cant heal if youre at your regular hp
            currrenthp +=healAmount;
        } else{
            System.out.println("You are already at max hp!");
        }
    }
}
