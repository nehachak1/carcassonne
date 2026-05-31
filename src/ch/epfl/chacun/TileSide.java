package ch.epfl.chacun;

import java.util.List;

/**
 * Tile side interface
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */

public sealed interface TileSide {

    /**
     * @return zones that touch the side represented by the tileSide
     */
    List<Zone> zones();

    /**
     * Compares the tileSide to a given one
     *
     * @param that tileSide it is compared to
     * @return True if the tileSide is the same as the given one
     */
    boolean isSameKindAs(TileSide that);

    /**
     * Tile side Forest record class
     *
     * @param forest that touches the side
     */
    record Forest(Zone.Forest forest) implements TileSide {
        /**
         * @return a list containing the forest that touches the side
         */
        @Override
        public List<Zone> zones() {
            return List.of(forest);
        }

        /**
         * Checks if the given tileSide  is a Forest
         *
         * @param that tileSide it is compared to
         * @return true if the given tileSide is a Forest
         */
        @Override
        public boolean isSameKindAs(TileSide that) {
            return that instanceof Forest;
        }
    }

    /**
     * Meadow record class
     *
     * @param meadow that touches the side
     */
    record Meadow(Zone.Meadow meadow) implements TileSide {

        /**
         * @return a list containing the meadow that touches the side
         */
        @Override
        public List<Zone> zones() {
            return List.of(meadow);
        }

        /**
         * Checks if the given tileSide  is a Meadow
         *
         * @param that tileSide it is compared to
         * @return true if the given tileSide is a Meadow
         */
        @Override
        public boolean isSameKindAs(TileSide that) {
            return that instanceof Meadow;
        }
    }

    /**
     * River record class
     *
     * @param meadow1 first meadow that touches the side and surrounds the river
     * @param river   that touches the side
     * @param meadow2 second meadow which touches the side and surrounds the river
     */
    record River(Zone.Meadow meadow1, Zone.River river, Zone.Meadow meadow2) implements TileSide {
        /**
         * @return a list containing the river and the meadows surrounding it
         */
        @Override
        public List<Zone> zones() {
            return List.of(meadow1, river, meadow2);
        }

        /**
         * Checks if the given tileSide  is a River
         *
         * @param that tileSide it is compared to
         * @return true if the given tileSide a River
         */
        @Override
        public boolean isSameKindAs(TileSide that) {
            return that instanceof River;
        }
    }
}