package shittymon;

import static java.lang.Math.max;
import static java.lang.Math.round;

public class DamageMove extends Move{
    private int damage;
    private int power;
    private String type;

    public DamageMove(String name, String type, int maxpp, int power){
        super(name, maxpp);
        this.power=power;
        this.type=type;
    }

    @Override
    public String apply(Creature creature1, Creature creature2) {
        if (usePp()) {
            double multiplier = TypeChart.getMultiplier(type, creature2.getType());
            damage = (int) max(1, round((double) power * creature1.getEffectiveAtk() / creature2.getCurrentDef() * multiplier * (creature1.getLevel() + 4) / 25));
            creature2.setCurrenthp(max(0, creature2.getCurrenthp() - damage)); // hp stops at 0
            return creature1.getName() + " used " + move_name + " dealing " + damage + " ! hp is now" + creature2.getCurrenthp();
        }
        else return "Move not used!";
    }
}
