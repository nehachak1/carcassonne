package ch.epfl.chacun;

/**
 * Pos record class
 * Position of a cell on the game board
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */
public record Pos(int x, int y) {

    /**
     * Position of the origin, i.e. central cell containing the starting tile
     */
    public static final Pos ORIGIN = new Pos(0, 0);

    /**
     * Translates a given position
     *
     * @param dX horizontal translation
     * @param dY vertical translation
     * @return new position after the translation
     */
    public Pos translated(int dX, int dY) {
        return new Pos(x + dX, y + dY);
    }

    /**
     * Gives position of the neighboring cell in the given direction
     *
     * @param direction given direction
     * @return position of the neighbor
     */
    public Pos neighbor(Direction direction) {
        return switch (direction) {
            case N -> translated(0, -1);
            case E -> translated(1, 0);
            case S -> translated(0, 1);
            case W -> translated(-1, 0);
        };
    }
}
