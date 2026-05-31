package ch.epfl.chacun;

import java.util.List;

/**
 * Rotation class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */

public enum Rotation {
    NONE, // No rotation
    RIGHT, // Quarter-turn to the right (clockwise)
    HALF_TURN, // Half turn rotation
    LEFT; // Quarter-turn to the left (counterclockwise)

    /**
     * List containing all the values of the enum Rotation
     */
    public static final List<Rotation> ALL = List.of(values());

    /**
     * Size of the list ALL, i.e. the number of elements in Rotation
     */
    public static final int COUNT = ALL.size();

    /**
     * adds a rotation to the receptor
     *
     * @param that Rotation that is added
     * @return Sum
     */

    public Rotation add(Rotation that) {
        return ALL.get((this.ordinal() + that.ordinal()) % COUNT);
    }

    /**
     *
     * @return negation of a given rotation
     */
    public Rotation negated() {
        return ALL.get((COUNT - this.ordinal()) % COUNT);
    }

    /**
     *
     * @return corresponding number of quarter-turns, clockwise
     */
    public int quarterTurnsCW() {
        return this.ordinal() % 4;
    }

    /**
     *
     * @return corresponding angle, in degree, clockwise
     */
    public int degreesCW() {
        return (this.ordinal() % 4) * 90;
    }
}