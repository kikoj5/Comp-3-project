package shittymon;

import java.util.ArrayList;

public class SingleBattle implements Battle {
    private final Creature creature1; //player
    private final Creature creature2;//enemy
    private final ArrayList<String> last_messages;

    public SingleBattle(Creature c1, Creature c2){
        this.creature1=c1;
        this.creature2=c2;
        this.last_messages= new ArrayList<>();
    }

    @Override
    public Creature getPlayer() {
        return creature1;
    }

    @Override
    public Creature getEnemy() {
        return creature2;
    }

    @Override
    public Creature getWinner() {
        if (creature1.isFainted()){ //if 1 dies, 2 wins
            return creature2;
        } else if (creature2.isFainted()) { //if 2 dies, 1 wins
            return creature1;
        }else return null; //if no one is dead no one won
    }

    @Override
    public boolean isOver() {
        return getWinner() != null; // if there is a winner, the game is over.
    }

    @Override
    public ArrayList<String> getLastMessages() {
        return last_messages;
    }

    @Override
    public void playTurn() { // the big one.

    }
}
