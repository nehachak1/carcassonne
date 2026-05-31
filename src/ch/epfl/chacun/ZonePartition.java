package ch.epfl.chacun;

import java.util.*;

/**
 * Zone Partition record class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */
public record ZonePartition<Z extends Zone>(Set<Area<Z>> areas) {
    /**
     * Constructor for ZonePartition
     * Makes the class immutable by copying the set
     *
     * @param areas set of areas that form the zone partition
     */
    public ZonePartition {
        areas = Set.copyOf(areas);
    }

    /**
     * ZonePartition second constructor
     * Initialize the partition with an empty set
     */
    public ZonePartition() {
        this(Collections.emptySet());
    }

    /**
     * Gives the area of this partition that contains the given zone
     *
     * @param zone that belongs to an area
     * @return area containing the given zone
     * @throws IllegalArgumentException if the given zone does not belong to any of the areas of the partition
     */
    public Area<Z> areaContaining(Z zone) {
        for (Area<Z> area : areas()) {
            if (area.zones().contains(zone)) {
                return area;
            }
        }
        throw new IllegalArgumentException();
    }

    /**
     * Builder class of ZonePartition
     */
    public final static class Builder<Z extends Zone> {
        private HashSet<Area<Z>> areas;

        /**
         * Constructor for Builder
         * initialize areas
         *
         * @param zonePartition from which it copies the set of areas
         */
        public Builder(ZonePartition<Z> zonePartition) {

            areas = new HashSet<>(zonePartition.areas());
        }

        /**
         * Adds a new area with only one zone and sets its open connections.
         *
         * @param zone            the zone to include in the new area
         * @param openConnections the number of connections this area can have
         */
        public void addSingleton(Z zone, int openConnections) {
            areas.add(new Area<>(Set.of(zone), Collections.emptyList(), openConnections));
        }

        /**
         * Adds an initial occupant of the specified color to the area containing the given zone
         *
         * @param zone  the zone in which to add the initial occupant
         * @param color the color of the initial occupant
         */
        public void addInitialOccupant(Z zone, PlayerColor color) {
            Area<Z> area = this.build().areaContaining(zone);
            List<PlayerColor> newOccupants = new ArrayList<>(area.occupants());
            Preconditions.checkArgument(newOccupants.isEmpty());
            newOccupants.add(color);
            areas.remove(area);
            areas.add(new Area<>(area.zones(), newOccupants, area.openConnections()));

        }

        /**
         * Removes an occupant of the specified color from the area containing the given zone
         *
         * @param zone  the zone from which to remove the occupant
         * @param color the color of the occupant to remove
         */
        public void removeOccupant(Z zone, PlayerColor color) {
            Area<Z> area = this.build().areaContaining(zone);
            List<PlayerColor> newOccupants = new ArrayList<>(area.occupants());
            Preconditions.checkArgument(newOccupants.contains(color));
            newOccupants.remove(color);
            areas.remove(area);
            areas.add(new Area<>(area.zones(), newOccupants, area.openConnections()));
        }

        /**
         * Removes all occupants from the specified area in the zone partition
         *
         * @param area the area from which to remove all occupants
         */
        public void removeAllOccupantsOf(Area<Z> area) {
            Preconditions.checkArgument(areas.contains(area));
            areas.remove(area);
            areas.add(area.withoutOccupants());
        }

        /**
         * Combines the areas containing the specified zones into
         * a single area in the zone partition.
         *
         * @param zone1 the first zone to be combined
         * @param zone2 the second zone to be combined
         */
        public void union(Z zone1, Z zone2) {
            Area<Z> area1 = this.build().areaContaining(zone1);
            Area<Z> area2 = this.build().areaContaining(zone2);
            if (area1 != area2) {
                areas.remove(area1);
                areas.remove(area2);
            } else {
                areas.remove(area1);
            }
            areas.add(area1.connectTo(area2));
        }

        /**
         * Builds and returns a ZonePartition instance based
         * on the areas currently in the builder.
         *
         * @return a ZonePartition instance representing the current state of the builder
         */
        public ZonePartition<Z> build() {

            return new ZonePartition<>(areas);
        }

    }
}

