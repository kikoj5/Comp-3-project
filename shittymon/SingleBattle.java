package shittymon;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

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

    private Creature getFirstCreature(){ // the creature with better spd goes 1st
        if(creature1.getCurrentSpd()>creature2.getCurrentSpd()){
            return creature1;
        } else if (creature2.getCurrentSpd()>creature1.getCurrentSpd()) {
            return creature2;
        }else {
            Random random= new Random();
            return random.nextBoolean() ? creature1:creature2;  //50/50 chance
        }

    }
    @Override
    public void playTurn() {
        if(isOver()){//check if the battle is over
            return;
        }
        last_messages.clear();//clears messages from last turn
        Creature first= getFirstCreature();
        Creature second= null;
        if (first==creature1){
            second= creature2;
        }else {
            second = creature1;
        }
        //first creatures turn
        if(!first.skipsAction()){
            if(first==getPlayer()){
                Scanner scanner=new Scanner(System.in);//scanner to be replaced with GUI
                System.out.println("What move do you want to use?");
                last_messages.add(getPlayer().getMove(scanner.nextInt()).apply(getPlayer(),getEnemy()));
                //big line huh? Asks the move the player wants to use, then uses it, and then it adds the message to the log.
            }else {
                last_messages.add(getEnemy().getRandomMove().apply(getEnemy(),getPlayer()));
            }
        }else{last_messages.add(first.getName()+" skipped turn...");}
        if(isOver()){return;} //check if first got the kill
        last_messages.addAll(first.takeStatusDamage());
        first.updateStatuses();
        if(isOver()){return;} //check if first got killed by statuses
        // second creature's turn
        if(!second.skipsAction()){
            if(second==getPlayer()){
                Scanner scanner=new Scanner(System.in);//scanner to be replaced with GUI
                System.out.println("What move do you want to use?");
                last_messages.add(getPlayer().getMove(scanner.nextInt()).apply(getPlayer(),getEnemy()));
            }else {
                last_messages.add(getEnemy().getRandomMove().apply(getEnemy(),getPlayer()));
            }
        }else{last_messages.add(second.getName()+" skipped turn...");}
        if(isOver()){return;}
        last_messages.addAll(second.takeStatusDamage());
        second.updateStatuses();
        if(isOver()){return;}
    }
}
