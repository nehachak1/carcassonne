package ch.epfl.chacun;

import java.util.Objects;

/**
 * Occupants record class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */

public record Occupant(Kind kind, int zoneId) {
    /**
     * Kind of occupant that can be placed by the player
     */
    public enum Kind {
        PAWN,
        HUT
    }

    /**
     * Constructs the occupant if the arguments are valid
     *
     * @param kind of the occupant
     * @param zoneId identifier of the zone
     * @throws NullPointerException if kind is null
     * @throws IllegalArgumentException if zoneId is negative
     */
    public Occupant {
        Objects.requireNonNull(kind);
        Preconditions.checkArgument(zoneId >= 0);
    }

    /**
     * Gives how many occupant of a given kind the player has
     *
     * @param kind of the occupants
     * @throws IllegalArgumentException by default
     * @return number of the player's occupants of the corresponding kind
     */
    public static int occupantsCount(Kind kind) {
        return switch (kind) {
            case PAWN -> 5;
            case HUT -> 3;
        };
    }


}
