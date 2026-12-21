package shittymon;


import static java.lang.Math.max;
import static java.lang.Math.round;

public class DamageMove extends Move{
    private double damage;
    private double power;

    public DamageMove(String name, float power){
        this.move_name=name;
        this.power=power;

    }
    @Override
    public String apply(Creature creature1, Creature creature2) {
        damage=max(1,round(power*creature1.getAtk()/creature1.getDef()*(creature1.getLevel()+4)/25));//missing *
        creature2.setCurrrenthp(creature2.getCurrrenthp()-damage);
        return creature1.getName()+" used "+move_name+" dealing "+damage+"! hp is now"+creature2.getCurrrenthp();

    }
}
