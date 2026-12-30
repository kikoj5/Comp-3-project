
package shittymon;
import java.util.ArrayList;
import java.util.Random;

public class Creature {
    private final String name;
    private final String id;
    private final String type;
    private final int hp;
    private int currenthp;
    private final int hpGrowth;
    private final int atk;
    private int currentAtk;
    private final int atkGrowth;
    private final int def;
    private int currentDef;
    private final int defGrowth;
    private final int spd;
    private int currentSpd;
    private final int spdGrowth;
    private int level;
    private String spritePath;
    private final Move[] moves;
    private ArrayList<StatusEffect> statuses = new ArrayList<StatusEffect>();
    private ArrayList<Integer> turnsLeft = new ArrayList<Integer>(); // same order as statuses

    public int getCurrenthp() {
        return currenthp;
    }

    public void setCurrenthp(int currenthp) {
        this.currenthp = currenthp;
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

    public int getCurrentAtk() {
        return currentAtk;
    }

    public int getCurrentSpd() {
        return currentSpd;
    }

    public int getCurrentDef() {
        return currentDef;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public Creature (String name, String id, String type, int hp,int hpGrowth, int atk,int atkGrowth,int def,int defGrowth, int spd,int spdGrowth,Move[] moves,String spritePath){
        this.name=name;
        this.id=id;
        this.type=type;
        this.hp=hp;
        this.level=1;
        this.currenthp=hp+hpGrowth*level;
        this.hpGrowth=hpGrowth;
        this.atk=atk;
        this.atkGrowth=atkGrowth;
        this.currentAtk = atk+atkGrowth*level;
        this.def=def;
        this.defGrowth=defGrowth;
        this.currentDef=def+defGrowth*level;
        this.spd=spd;
        this.spdGrowth=spdGrowth;
        this.currentSpd=spd+spdGrowth*level;

        if (moves==null ||moves.length != 4) {//creature must have 4 moves.
            throw new IllegalArgumentException("A creature must have exactly 4 moves");
        }
        for (int i=0;i<4;i++){
            if (moves[i]==null){
                throw new IllegalArgumentException("Invalid moves");
            }
        }
        this.moves=moves;
        this.spritePath=spritePath;

    }
    public void setLevel(int i){ //for loading a creature
        if(i>=1) {
            this.level=i;
            currentAtk = atk + atkGrowth * level;
            currentDef = def + defGrowth * level;
            currentSpd = spd + spdGrowth * level;
            currenthp = hp + hpGrowth * level;
        }else throw new IllegalArgumentException("Saved creature has invalid level");
    }
    public void levelUp(){
        level++;
        currentAtk= atk+atkGrowth*level;
        currentDef= def+defGrowth*level;
        currentSpd= spd+spdGrowth*level;
        currenthp= hp+hpGrowth*level;
        System.out.println(name+" has leveled up to level "+level+"!");
    }

       public int heal(int healAmount) {
        if (healAmount <= 0 || currenthp >= getMaxHp()) {
            return 0;
        }
        currenthp += healAmount; // allows overhealing when under max hp
        return healAmount;
    }

    // getting the same status again just resets it to 3 turns
    public void addStatus(StatusEffect effect) {
        int position = statuses.indexOf(effect);
        if (position == -1) {
            statuses.add(effect);
            turnsLeft.add(3);
        } else {
            turnsLeft.set(position, 3);
        }
    }
        public int getMaxHp() {
        return hp + hpGrowth * level;
    }

    public boolean isFainted() {
        return currenthp <= 0;
    }

    // attack after Weaken
    public int getEffectiveAtk() {
        double value = currentAtk;
        for (int i = 0; i < statuses.size(); i++) {
            value = value * statuses.get(i).getAtkMultiplier();
        }
        return Math.max(1, (int) Math.round(value));
    }

    // paralysis can make the creature lose its action
    public boolean skipsAction() {
        boolean skips = false;
        Random random= new Random();
        for (int i = 0; i < statuses.size(); i++) {
            if (random.nextDouble() < statuses.get(i).getSkipChance()) {
                skips = true;
            }
        }
        return skips;
    }

    public ArrayList<String> takeStatusDamage() {
        ArrayList<String> messages = new ArrayList<String>();
        for (int i = 0; i < statuses.size(); i++) {
            int fraction = statuses.get(i).getDamageFraction();
            if (fraction > 0 && !isFainted()) {
                int damage = Math.max(1, getMaxHp() / fraction);
                currenthp = Math.max(0, currenthp - damage);
                messages.add(name + " lost " + damage + " HP from " + statuses.get(i).getName() + ".");
            }
        }
        return messages;
    }

    public void updateStatuses() {
        // backwards, so removing one doesn't skip the next
        for (int i = statuses.size() - 1; i >= 0; i--) {
            int left = turnsLeft.get(i) - 1;
            if (left == 0) {
                statuses.remove(i);
                turnsLeft.remove(i);
            } else {
                turnsLeft.set(i, left);
            }
        }
    }

    public void setSpritePath(String spritePath) {
        this.spritePath = spritePath;
    }

    public String getSpritePath() {
        return spritePath;
    }

    public void resetForBattle() {
        currenthp = getMaxHp();
        for (int i = 0; i < moves.length; i++) {
            moves[i].setCurrentpp(moves[i].getMaxpp());
        }
        statuses.clear();
        turnsLeft.clear();
    }
    public Move getMove(int i){ // player picks 1 to 4 for the move because its more natural
        return moves[i-1]; // subtract 1 bc the indexes start at 0.
    }
    public Move getRandomMove(){ //gets a random move (for the AI)
        Random random= new Random();
        ArrayList<Move> movesPP= new ArrayList<Move>();
        for(int i=0; i<4;i++){
           if(moves[i].getCurrentpp()>0){
               movesPP.add(moves[i]);
           }
        }
        if (!movesPP.isEmpty()) {
            return movesPP.get(random.nextInt(movesPP.size()));
        }else return DamageMove.FALLBACK;
    }

    public int getHpGrowth() {
        return hpGrowth;
    }

    public int getAtkGrowth() {
        return atkGrowth;
    }

    public int getDefGrowth() {
        return defGrowth;
    }

    public int getSpdGrowth() {
        return spdGrowth;
    }
}
