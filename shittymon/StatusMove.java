package shittymon;

public class StatusMove extends Move{
    private StatusEffect effect;

    public StatusMove(String name, StatusEffect effect, int maxpp){
        super(name, maxpp);
        this.effect=effect;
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
