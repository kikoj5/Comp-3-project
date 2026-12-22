package shittymon;

public abstract class Move {
    protected String move_name;
    private int maxpp;
    private int currentpp;

    public Move(String name, int maxpp){
        this.move_name=name;
        this.maxpp=maxpp;
        this.currentpp=maxpp;
    }
    public String getMove_name() {
        return move_name;
    }
    public int getMaxpp() {
        return maxpp;
    }

    public int getCurrentpp() {
        return currentpp;
    }

    public void setCurrentpp(int currentpp) {
        this.currentpp = currentpp;
    }
    public boolean usePp(){ //checks if there is still pp left, and uses it.
        if(getCurrentpp()>0) {
            setCurrentpp(currentpp - 1);
            return true;
        }
        else{
            System.out.println("Cant do that, out of PP!!");
            return false;
        }
    }
    public abstract String apply(Creature creature1, Creature creature2);
    //creature1 uses the move on creature2
}
