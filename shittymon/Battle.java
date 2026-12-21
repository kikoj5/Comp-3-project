package shittymon;

public class Battle {
    public Creature creature1;
    public Creature creature2;

    public Battle(Creature c1, Creature c2){
        this.creature1=c1;
        this.creature2=c2;
    }

    public void useMove(){
        Creature.useMove();
    }


}
