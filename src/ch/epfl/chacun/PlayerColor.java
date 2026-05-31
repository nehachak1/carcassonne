package ch.epfl.chacun;

import java.util.List;

/**
 * Player Color class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */

public enum PlayerColor {

    RED, // for the red player
    BLUE, // for the blue player
    GREEN, // for the green player
    YELLOW, // for the yellow player
    PURPLE; // for the purple player

    /**
     * List containing all the values of the enum PlayerColor
     */
    public static final List<PlayerColor> ALL = List.of(values());


}
