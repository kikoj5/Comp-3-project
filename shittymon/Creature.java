package shittymon;

public class Creature {
    private String name;
    private String id;
    private int hp;
    private int atk;
    private int def;
    private int spd;
    private int level;
    private int growth; // how much will stats grow on level up (same for all stats for now)
    private Move[] moves;

    public Creature (String name, String id, int hp, int atk, int def,int spd,int growth,Move[] moves ){
        this.name=name;
        this.id=id;
        this.hp=hp;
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
    public void useMove(int movenum){//selects which move to use (movenum) and uses it
        if (moves[movenum].type="damage"){

            }
        }
    }
}
