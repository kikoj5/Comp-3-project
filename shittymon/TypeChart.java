package shittymon;

public class TypeChart {
    private static final String[] TYPES = {"Fire", "Water", "Crystal"};

    // row = type of the move, column = type of the target
    private static final double[][] CHART = {
            {1.0, 0.5, 2.0},   // Fire
            {2.0, 1.0, 0.5},   // Water
            {0.5, 2.0, 1.0}    // Crystal
    };

    public static double getMultiplier(String moveType, String targetType) {
        return CHART[indexOf(moveType)][indexOf(targetType)];
    }

    private static int indexOf(String type) {
        for (int i = 0; i < TYPES.length; i++) {
            if (TYPES[i].equals(type)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Unknown type: " + type);
    }
}
