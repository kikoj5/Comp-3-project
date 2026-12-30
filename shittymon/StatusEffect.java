package shittymon;

public class StatusEffect {
    // nothing in here changes, so the moves can share these
    public static final StatusEffect POISON = new StatusEffect("Poison", 8, 0, 1);
    public static final StatusEffect PARALYSIS = new StatusEffect("Paralysis", 0, 0.25, 1);
    public static final StatusEffect WEAKEN = new StatusEffect("Weaken", 0, 0, 0.5);

    private final String name;
    private final int damageFraction; // 8 means 1/8 of max hp per turn
    private final double skipChance;
    private final double atkMultiplier;

    public StatusEffect(String name, int damageFraction, double skipChance, double atkMultiplier) {
        this.name = name;
        this.damageFraction = damageFraction;
        this.skipChance = skipChance;
        this.atkMultiplier = atkMultiplier;
    }

    public String getName() {
        return name;
    }

    public int getDamageFraction() {
        return damageFraction;
    }

    public double getSkipChance() {
        return skipChance;
    }

    public double getAtkMultiplier() {
        return atkMultiplier;
    }

}
