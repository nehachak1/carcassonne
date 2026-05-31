package ch.epfl.chacun;

import java.util.List;

/**
 * Zone Interface
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */

public sealed interface Zone {
    /**
     * Special power that a zone can have
     *
     * @author Neha Chakraborty (373384)
     * @author Noémie Egger (374965)
     */
    enum SpecialPower {
        SHAMAN,
        LOGBOAT,
        HUNTING_TRAP,
        PIT_TRAP,
        WILD_FIRE,
        RAFT
    }

    /**
     * @return identifier of the zone
     */
    int id();

    /**
     * @return identifier of the tile containing the zone
     */
    default int tileId() {
        return tileId(id());
    }

    /**
     * @return local identifier of the zone in the tile that contains it
     */
    default int localId() {
        return localId(id());
    }

    /**
     * Gives the special power of the zone if it has one
     *
     * @return special power of the zone
     */
    default SpecialPower specialPower() {
        return null;
    }

    /**
     * Gives the identifier of the tile containing a given zone
     *
     * @param zoneId identifier of the given zone
     * @return identifier of the tile containing the zone
     */
    static int tileId(int zoneId) {
        return zoneId / 10;
    }

    /**
     * Give the local identifier of the zone in the tile that contains it
     *
     * @param zoneId identifier of the given zone
     * @return local identifier of the zone
     */
    static int localId(int zoneId) {
        return zoneId % 10;
    }

    /**
     * Forest record class
     *
     * @param id   identifier of the zone
     * @param kind of the forest
     */
    record Forest(int id, Kind kind) implements Zone {
        /**
         * Kind of forest
         */
        public enum Kind {
            PLAIN,
            WITH_MENHIR,
            WITH_MUSHROOMS
        }
    }

    /**
     * Meadow record class
     *
     * @param id           identifier of the zone
     * @param animals      that are in the meadow
     * @param specialPower of the zone, can be null
     */
    record Meadow(int id, List<Animal> animals, SpecialPower specialPower) implements Zone {
        public Meadow {
            animals = List.copyOf(animals);
        }
    }

    /**
     * Water interface
     */
    sealed interface Water extends Zone {

        /**
         * @return number of fish in the zone
         */
        int fishCount();
    }

    /**
     * Lake record class
     *
     * @param id           identifier of the zone
     * @param fishCount    number of fish in the lake
     * @param specialPower of the zone, can be null
     */
    record Lake(int id, int fishCount, SpecialPower specialPower) implements Water {

    }

    /**
     * River record class
     *
     * @param id        identifier of the zone
     * @param fishCount number of fish in the river
     * @param lake      to which the river is connected, can be null
     */
    record River(int id, int fishCount, Lake lake) implements Water {
        /**
         * True if the river is connected to a lake, i.e. the attribute lake is not null
         *
         * @return True if the river is connected to a lake
         */
        public boolean hasLake() {
            return lake != null;
        }
    }
}