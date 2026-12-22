package shittymon;


import static java.lang.Math.max;
import static java.lang.Math.round;

public class DamageMove extends Move{
    private int damage;
    private int power;

    public DamageMove(String name,int maxpp,int power){
        super(name, maxpp);
        this.power=power;

    }
    @Override
    public String apply(Creature creature1, Creature creature2) {
        if (usePp()) {
            damage = max(1, round((float) (power * creature1.getAtk()) / creature2.getDef() * (creature1.getLevel() + 4) / 25));
            //missing *type multiplier. float is cast temporarily for the division to be more accurate. the final damage is an int.
            creature2.setCurrrenthp(creature2.getCurrrenthp() - damage);
            return creature1.getName() + " used " + move_name + " dealing " + damage + " ! hp is now" + creature2.getCurrrenthp();
        }
        else return "Move not used!";
    }
}
