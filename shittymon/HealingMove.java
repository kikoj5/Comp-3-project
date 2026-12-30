package shittymon;

public class HealingMove extends Move{
    private int healAmount;

    public HealingMove(String name, int healAmount, int maxpp){
        super(name, maxpp);
        this.healAmount=healAmount;
    }

    public int getHealAmount() {
        return healAmount;
    }

    @Override
    public String apply(Creature creature1, Creature creature2){
        if(usePp()) {
            int healed = creature1.heal(healAmount); // only heals the user
            return creature1.getName() + " used " + move_name + " and recovered " + healed + " HP.";
        }
        else return "Move not used!";
    }
}
