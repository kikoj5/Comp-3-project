package shittymon;

public class StatusMove extends Move{
    private final StatusEffect effect;

    public StatusMove(String name, StatusEffect effect, int maxpp){
        super(name, maxpp);
        if(effect==null){
            throw new IllegalArgumentException("Status effect cannot be null.");
        }
        this.effect=effect;
    }

    public StatusEffect getEffect() {
        return effect;
    }

    @Override
    public String apply(Creature creature1, Creature creature2){
        if(usePp()){
        creature2.addStatus(effect);
        return creature1.getName()+" used "+move_name+"! "+creature2.getName()+" has "+effect.getName()+".";
        }else {
            return "move not used!";
        }
    }

}
