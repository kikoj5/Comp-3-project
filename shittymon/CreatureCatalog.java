package shittymon;

import java.util.ArrayList;

public class CreatureCatalog {
    private ArrayList<Creature> catalog=new ArrayList<>();


    public void addCreature(Creature creature){
        //check if creature ID is already there
        for (int i = 0; i < catalog.size(); i++) {
            if(creature.getId().equals(catalog.get(i).getId())){
                throw new IllegalArgumentException("There is a creature with this id saved.");
            }
        }
        catalog.add(creature);
    }

    public ArrayList<Creature> getCatalog() {
        return new ArrayList<>(catalog);
        //we make a copy so other classes don't mess with the catalog itself
    }
    public ArrayList<String> creatureToLines(Creature creature){
        ArrayList<String> lines= new ArrayList<>();
        //creature attributes
        lines.add("CREATURE");
        lines.add(creature.getName());
        lines.add(creature.getId());
        lines.add(creature.getType());
        lines.add(String.valueOf(creature.getLevel()));
        lines.add(String.valueOf(creature.getHp()));
        lines.add(String.valueOf(creature.getHpGrowth()));
        lines.add(String.valueOf(creature.getAtk()));
        lines.add(String.valueOf(creature.getAtkGrowth()));
        lines.add(String.valueOf( creature.getDef()));
        lines.add(String.valueOf(creature.getDefGrowth()));
        lines.add(String.valueOf(creature.getSpd()));
        lines.add(String.valueOf(creature.getSpdGrowth()));
        if (creature.getSpritePath()!=null){
            lines.add(creature.getSpritePath());
        }else {throw new IllegalArgumentException("Invalid sprite path");}
        //moves
        for (int i = 0; i <4; i++) {
            if(creature.getMove(i) instanceof DamageMove){
                lines.add("DAMAGE");
                lines.add(creature.getMove(i).getMove_name());
                lines.add(String.valueOf(creature.getMove(i).getMaxpp()));
                lines.add(((DamageMove) creature.getMove(i)).getType());
                lines.add(String.valueOf(((DamageMove) creature.getMove(i)).getPower()));
            } else if (creature.getMove(i) instanceof HealingMove) {
                lines.add("HEALING");
                lines.add(creature.getMove(i).getMove_name());
                lines.add(String.valueOf(creature.getMove(i).getMaxpp()));
                lines.add(String.valueOf(((HealingMove) creature.getMove(i)).getHealAmount()));

            }else if (creature.getMove(i) instanceof StatusMove){
                lines.add("STATUS");
                lines.add(creature.getMove(i).getMove_name());
                lines.add(String.valueOf(creature.getMove(i).getMaxpp()));
                lines.add(((StatusMove) creature.getMove(i)).getEffect().getName());
            }else{throw new IllegalArgumentException("Invalid move type");}
        }
        lines.add("END CREATURE");
        return lines;


    }
}
