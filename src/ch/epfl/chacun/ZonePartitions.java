package ch.epfl.chacun;

import java.util.Collections;

/**
 * MessageBoard record class
 *
 * @param forests      partition of forests
 * @param meadows      partition of meadows
 * @param rivers       partition of rivers
 * @param riverSystems partition of river systems
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */
public record ZonePartitions(ZonePartition<Zone.Forest> forests, ZonePartition<Zone.Meadow> meadows,
                             ZonePartition<Zone.River> rivers, ZonePartition<Zone.Water> riverSystems) {

    /**
     * Group of for empty partitions
     */
    public static final ZonePartitions EMPTY = new ZonePartitions(new ZonePartition<>(Collections.emptySet()), new ZonePartition<>(Collections.emptySet()), new ZonePartition<>(Collections.emptySet()), new ZonePartition<>(Collections.emptySet()));

    /**
     * Builder class of ZonePartitions
     */
    public static final class Builder { //<Z extends Zone>
        private ZonePartition.Builder<Zone.Forest> forestsBuilder;
        private ZonePartition.Builder<Zone.Meadow> meadowsBuilder;
        private ZonePartition.Builder<Zone.River> riversBuilder;
        private ZonePartition.Builder<Zone.Water> riverSystemsBuilder;

        /**
         * @param initial the initial ZonePartitions to build upon
         */
        public Builder(ZonePartitions initial) {
            forestsBuilder = new ZonePartition.Builder<>(initial.forests);
            meadowsBuilder = new ZonePartition.Builder<>(initial.meadows);
            riversBuilder = new ZonePartition.Builder<>(initial.rivers);
            riverSystemsBuilder = new ZonePartition.Builder<>(initial.riverSystems);
        }

        public ZonePartitions build() {
            return new ZonePartitions(forestsBuilder.build(), meadowsBuilder.build(), riversBuilder.build(), riverSystemsBuilder.build());
        }

        /**
         * Adds a tile to the partitions
         *
         * @param tile the tile to add
         */
        public void addTile(Tile tile) {
            int[] openConnections = new int[10];

            for (Zone zone : tile.zones()) {
                for (TileSide side : tile.sides()) {
                    for (Zone sideZone : side.zones()) {
                        if (sideZone == zone) {
                            openConnections[zone.localId()]++;
                        }
                    }
                }
            }

            for (Zone zone : tile.zones()) {
                if (zone instanceof Zone.River river && river.hasLake()) {
                    openConnections[river.localId()]++;
                } else if (zone instanceof Zone.Lake lake) {
                    openConnections[lake.localId()]++;
                }
            }

            for (Zone zone : tile.zones()) {
                switch (zone) {
                    case Zone.Forest forest -> forestsBuilder.addSingleton(forest, openConnections[zone.localId()]);
                    case Zone.Meadow meadow -> meadowsBuilder.addSingleton(meadow, openConnections[zone.localId()]);
                    case Zone.River river -> {
                        if (river.hasLake()) {
                            riversBuilder.addSingleton(river, openConnections[river.localId()]-1);
                        } else {
                            riversBuilder.addSingleton(river, openConnections[river.localId()]);
                        }
                        riverSystemsBuilder.addSingleton(river, openConnections[river.localId()]);
                    }
                    case Zone.Lake lake -> riverSystemsBuilder.addSingleton(lake, openConnections[zone.localId()]);
                }
            }

            for (Zone zone : tile.zones()) {
                if (zone instanceof Zone.River river && river.hasLake()) {
                    riverSystemsBuilder.union(river, river.lake());
                }
            }
        }

        /**
         * Connects two tile sides
         *
         * @param s1 the first tile side
         * @param s2 the second tile side
         * @throws IllegalArgumentException if the tile sides are not of the same kind
         */
        public void connectSides(TileSide s1, TileSide s2) {
            Preconditions.checkArgument(s1.getClass().equals(s2.getClass()));
            switch (s1) {
                case TileSide.Meadow(Zone.Meadow m1) when s2 instanceof TileSide.Meadow(Zone.Meadow m2) ->
                        this.meadowsBuilder.union(m1, m2);
                case TileSide.Forest(Zone.Forest f1) when s2 instanceof TileSide.Forest(Zone.Forest f2) ->
                        this.forestsBuilder.union(f1, f2);
                case TileSide.River(Zone.Meadow m3, Zone.River r1, Zone.Meadow m4) when s2 instanceof TileSide.River(
                        Zone.Meadow m5, Zone.River r2, Zone.Meadow m6
                ) -> {
                    this.riversBuilder.union(r1, r2);
                    this.meadowsBuilder.union(m3, m5);
                    this.meadowsBuilder.union(m4, m6);
                }
                default -> throw new IllegalArgumentException();
            }
        }

        /**
         * Adds an initial occupant to a zone
         *
         * @param player       the player color of the occupant
         * @param occupantKind the kind of occupant
         * @param occupiedZone the zone where the occupant is added
         */
        public void addInitialOccupant(PlayerColor player, Occupant.Kind occupantKind, Zone occupiedZone) {
            switch (occupiedZone) {
                case Zone.Forest forest -> {
                    Preconditions.checkArgument(occupantKind == Occupant.Kind.PAWN);
                    forestsBuilder.addInitialOccupant(forest, player);
                }
                case Zone.Meadow meadow -> {
                    Preconditions.checkArgument(occupantKind == Occupant.Kind.PAWN);
                    meadowsBuilder.addInitialOccupant(meadow, player);
                }
                case Zone.River river -> {
                    Preconditions.checkArgument(occupantKind == Occupant.Kind.PAWN);
                    riversBuilder.addInitialOccupant(river, player);
                }
                case Zone.Lake lake -> {
                    Preconditions.checkArgument(occupantKind == Occupant.Kind.HUT);
                    riverSystemsBuilder.addInitialOccupant(lake, player);
                }
                default -> throw new IllegalArgumentException();
            }
        }

        /**
         * Removes a pawn occupant from a zone
         *
         * @param player       the player color of the pawn to remove
         * @param occupiedZone the zone from which to remove the pawn
         */
        public void removePawn(PlayerColor player, Zone occupiedZone) {
            switch (occupiedZone) {
                case Zone.Forest forest -> forestsBuilder.removeOccupant(forest, player);
                case Zone.Meadow meadow -> meadowsBuilder.removeOccupant(meadow, player);
                case Zone.River river -> riversBuilder.removeOccupant(river, player);
                default -> throw new IllegalArgumentException();
            }
        }

        /**
         * Clears gatherers from a forest area
         *
         * @param forest the forest area from which to clear gatherers
         */
        public void clearGatherers(Area<Zone.Forest> forest) {
            forestsBuilder.removeAllOccupantsOf(forest);
        }

        /**
         * Clears fishers from a river area
         *
         * @param river the river area from which to clear fishers
         */
        public void clearFishers(Area<Zone.River> river) {
            riversBuilder.removeAllOccupantsOf(river);
        }

    }
}
