package ch.epfl.chacun;

import java.util.List;
/**
 * Direction class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */

public enum Direction {
    N,// North
    E, // East
    S, // South
    W; // West

    /**
     * List containing all the values of the enum Direction
     */
    public static final List<Direction> ALL = List.of(values());

    /**
     * Size of the list ALL, i.e. the number of elements in Direction
     */
    public static final int COUNT = ALL.size();

    /**
     *
     * @param rotation that is applied
     * @return Corresponding direction after the rotation has been applied
     */
    public Direction rotated(Rotation rotation) {
        int index = this.ordinal();
        int rotatedIndex = (index + rotation.ordinal()) % COUNT;
        return values()[rotatedIndex];
    }

    /**
     *
     * @return opposite of the receptor's direction
     */
    public Direction opposite() {
        int oppositeIndex = (this.ordinal() + COUNT / 2) % COUNT;
        return values()[oppositeIndex];
    }
}

