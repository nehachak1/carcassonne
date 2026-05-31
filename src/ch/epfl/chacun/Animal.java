package ch.epfl.chacun;

/**
 * Animal class
 *
 * @param id   ID of the animal
 * @param kind Kind of the animal
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */
public record Animal(int id, Kind kind) {
    /**
     * Kind of the animal that is in the meadow
     */
    public enum Kind {
        MAMMOTH,
        AUROCHS,
        DEER,
        TIGER
    }

    /**
     * @return identifier of the tile on which the animal appears
     */
    public int tileId() {
        return id / 100;
    }
}
