package ch.epfl.chacun;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Tile record class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */

public record Tile(int id, Kind kind, TileSide n, TileSide e, TileSide s, TileSide w) {

    public enum Kind {
        START, // starting point tile
        NORMAL, // normal state tile
        MENHIR // tile containing a large stone
    }

    /**
     * @return A list containing the four sides of the tile.
     */
    public List<TileSide> sides() {

        return List.of(n, e, s, w);
    }

    /**
     * @return A set containing all the zones from each side of the tile.
     */
    public Set<Zone> sideZones() {
        Set<Zone> sideZones = new HashSet<>();
        for (TileSide side : sides()) {
            sideZones.addAll(side.zones());
        }
        return sideZones;
    }

    /**
     * Retrieves all the zones present on the tile, including any additional zones
     * resulting from rivers connected to lakes.
     *
     * @return A set containing all the zones present on the tile.
     */
    public Set<Zone> zones() {
        Set<Zone> allZones = sideZones();
        for (Zone zone : sideZones()) {
            if (zone instanceof Zone.River river) {
                if (river.hasLake()) {
                    allZones.add(river.lake());
                }
            }
        }
        return allZones;
    }


}
