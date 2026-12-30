package shittymon;

import java.util.ArrayList;

public interface Battle {
//all abstract methods, so no body.
    void playTurn(Move playerMove);
    boolean isOver();
    Creature getWinner();
    Creature getPlayer();
    Creature getEnemy();
    ArrayList<String> getLastMessages();
}
