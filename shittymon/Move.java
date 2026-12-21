package shittymon;

public abstract class Move {
    public String type;
    protected String move_name;
    private int maxpp;
    private int currentpp;

    public abstract String apply(Creature creature1, Creature creature2);
    //creature1 uses the move on creature2
}
