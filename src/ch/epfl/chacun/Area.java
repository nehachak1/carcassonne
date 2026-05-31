package ch.epfl.chacun;

import java.util.*;

import static ch.epfl.chacun.Zone.Forest.Kind.WITH_MENHIR;
import static ch.epfl.chacun.Zone.Forest.Kind.WITH_MUSHROOMS;

/**
 * Area record class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */
public record Area<Z extends Zone>(Set<Z> zones, List<PlayerColor> occupants, int openConnections) {
    /**
     * Constructor for Area
     * Sorts occupant and makes the class immutable by copying the lists and sets
     *
     * @param zones           set of zones that form the area
     * @param occupants       colors of players occupying the area, sorted by color
     * @param openConnections number of this area's open connections
     * @throws IllegalArgumentException if openConnections is negative
     */
    public Area {
        Preconditions.checkArgument(openConnections >= 0);
        zones = Set.copyOf(zones);
        List<PlayerColor> sortedList = new ArrayList<>(occupants);
        Collections.sort(sortedList);
        occupants = List.copyOf(sortedList);
    }

    /**
     * Checks is the given forest has at least one menhir
     *
     * @param forest that is under consideration
     * @return true iff the forest has at least one menhir
     */
    public static boolean hasMenhir(Area<Zone.Forest> forest) {
        for (Zone.Forest zone : forest.zones()) {
            if (zone.kind() == WITH_MENHIR) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gives the number of mushroom groups that the given forest has
     *
     * @param forest that is under consideration
     * @return number of mushroom groups in the forest
     */
    public static int mushroomGroupCount(Area<Zone.Forest> forest) {
        int mushroomCount = 0;
        for (Zone.Forest zone : forest.zones()) {
            if (zone.kind() == WITH_MUSHROOMS) {
                mushroomCount += 1;
            }
        }
        return mushroomCount;
    }

    /**
     * Gives the set of animals that are not cancelled and that are in the given meadow
     *
     * @param meadow           that is under consideration
     * @param cancelledAnimals animals that are cancelled, not counted in this set
     * @return set of animals that are not in cancelledAnimals and that are in the meadow
     */
    public static Set<Animal> animals(Area<Zone.Meadow> meadow, Set<Animal> cancelledAnimals) {
        Set<Animal> allAnimals = new HashSet<>();
        for (Zone.Meadow zone : meadow.zones()) {
            allAnimals.addAll(zone.animals());
        }
        allAnimals.removeAll(cancelledAnimals);
        return allAnimals;
    }

    /**
     * Gives the number of fish that are in the given river or in a lake at its end
     *
     * @param river that is under consideration
     * @return number of fish in this river or in a lake at its end
     */
    public static int riverFishCount(Area<Zone.River> river) {
        int fishCount = 0;
        Set<Zone.Lake> lakes = new HashSet<>();
        for (Zone.River zone : river.zones()) {
            fishCount += zone.fishCount(); // Adds number of fish in this river
            if (zone.hasLake() && lakes.add(zone.lake())) { // Checks if this river has a lake and if it has not already been considered
                fishCount += zone.lake().fishCount();
            }
        }
        return fishCount;
    }

    /**
     * Gives the number of fish that are in the given river system
     *
     * @param riverSystem that is under consideration
     * @return number of fish in this river system
     */
    public static int riverSystemFishCount(Area<Zone.Water> riverSystem) {
        int fishCount = 0;
        for (Zone.Water zone : riverSystem.zones()) {
            fishCount += zone.fishCount(); // Adds number of fish in this zone of the river system
        }
        return fishCount;
    }

    /**
     * Gives the number of lakes that are in this river system
     *
     * @param riverSystem that is under consideration
     * @return number of lakes in this river system
     */
    public static int lakeCount(Area<Zone.Water> riverSystem) {
        int lakeCount = 0;
        for (Zone.Water zone : riverSystem.zones()) {
            if (zone instanceof Zone.Water.Lake) {
                lakeCount += 1; // Adds 1 to the lakeCount if this zone is a lake
            }
        }
        return lakeCount;
    }

    /**
     * @return True iff this area is closed
     */
    public boolean isClosed() {
        return openConnections() == 0;
    }

    /**
     * @return True iff this area has at least one occupant
     */
    public boolean isOccupied() {
        return !occupants().isEmpty();
    }

    /**
     * @return set of the majority occupants of this area
     */

    public Set<PlayerColor> majorityOccupants() {
        int[] colors = new int[PlayerColor.values().length]; // Index 0 for RED, 1 for BLUE, 2 for GREEN, 3 for YELLOW, 4 for PURPLE
        for (PlayerColor occupant : occupants) {
            colors[occupant.ordinal()]++;
        }
        int max = 0;
        for (int count : colors) {
            max = Math.max(max, count);
        }
        if (max > 0) {
            Set<PlayerColor> majorityOccupants = new HashSet<>();
            for (PlayerColor color : PlayerColor.values()) {
                if (colors[color.ordinal()] == max) {
                    majorityOccupants.add(color);
                }
            }
            return majorityOccupants;
        } else {
            return Collections.emptySet();
        }
    }

    /**
     * Gives the area resulting from the connection between this area and the given one
     *
     * @param that area to which this area is connected
     * @return resulting area
     */
    public Area<Z> connectTo(Area<Z> that) {
        if (equals(that)) {
            return new Area<>(zones(), occupants(), openConnections() - 2);
        } else {
            Set<Z> newZones = new HashSet<>(zones());
            newZones.addAll(that.zones());
            List<PlayerColor> newOccupants = new ArrayList<>(occupants());
            newOccupants.addAll(that.occupants());
            return new Area<>(newZones, newOccupants, openConnections() + that.openConnections() - 2);
        }
    }

    /**
     * Adds one occupant of the given color to this area
     *
     * @param occupant that occupies this area
     * @return this area with its first occupant
     * @throws IllegalArgumentException if this area is already occupied
     */
    public Area<Z> withInitialOccupant(PlayerColor occupant) {
        Preconditions.checkArgument(occupants().isEmpty());
        return new Area<>(zones(), List.of(occupant), openConnections());
    }

    /**
     * Removes one occupant of the given color from this area
     *
     * @param occupant that is removed from this area
     * @return this area with one less occupant of the given color
     * @throws IllegalArgumentException if there is no occupant of the given color
     */
    public Area<Z> withoutOccupant(PlayerColor occupant) {
        List<PlayerColor> newOccupants = new ArrayList<>(occupants());
        Preconditions.checkArgument(newOccupants.contains(occupant));
        newOccupants.remove(occupant);
        return new Area<>(zones(), newOccupants, openConnections());
    }

    /**
     * @return this area with all the occupants removed
     */
    public Area<Z> withoutOccupants() {

        return new Area<>(zones(), new ArrayList<>(), openConnections());
    }

    /**
     * @return set of identifiers of tiles containing this area
     */
    public Set<Integer> tileIds() {
        Set<Integer> tileIds = new HashSet<>();
        for (Z zone : zones()) {
            tileIds.add(zone.tileId());
        }
        return tileIds;
    }

    /**
     * Returns the zone of this area, if it has one, that has the given special power
     *
     * @param specialPower we want the zone to have
     * @return the zone that has the given special power, can be null
     */
    public Zone zoneWithSpecialPower(Zone.SpecialPower specialPower) {
        for (Zone zone : zones()) {
            if (zone.specialPower() == specialPower) {
                return zone;
            }
        }
        return null;
    }
}
