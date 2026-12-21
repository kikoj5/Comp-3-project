package shittymon;

public class DamageMove extends Move{
    private int damage;
    private String type;

    public DamageMove(String name,int damage){
        this.move_name=name;
        this.damage=damage;
        this.type="damage";
    }
}
