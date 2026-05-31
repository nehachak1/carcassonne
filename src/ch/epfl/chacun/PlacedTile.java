package ch.epfl.chacun;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Placed Tile record class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */
public record PlacedTile(Tile tile, PlayerColor placer, Rotation rotation, Pos pos, Occupant occupant) {
    public PlacedTile {
        Objects.requireNonNull(tile);
        Objects.requireNonNull(rotation);
        Objects.requireNonNull(pos);
    }

    /**
     * Constructor for PLacedTile object.
     *
     * @param tile     to be placed
     * @param placer   player who placed the tile
     * @param rotation of the tile
     * @param pos      the position where the tile is placed
     */
    public PlacedTile(Tile tile, PlayerColor placer, Rotation rotation, Pos pos) {
        this(tile, placer, rotation, pos, null);
    }

    /**
     * @return the id of the tile
     */
    public int id() {
        return tile.id();
    }

    /**
     * @return the kind of the tile
     */
    public Tile.Kind kind() {
        return tile.kind();
    }

    /**
     * @param direction The direction to which the side is relative.
     * @return The tile side facing the specified direction after considering rotation.
     */
    public TileSide side(Direction direction) {
        int index = (direction.ordinal() - rotation.ordinal() + Direction.COUNT) % Direction.COUNT;
        TileSide[] sides = {tile.n(), tile.e(), tile.s(), tile.w()};
        return sides[index];
    }

    /**
     * @param id The ID of the zone to search for.
     * @return The zone with the specified ID.
     * @throws IllegalArgumentException If no zone with the specified ID is found.
     */
    public Zone zoneWithId(int id) {
        for (Zone zone : tile.zones()) {
            if (zone.id() == id) {
                return zone;
            }
        }
        throw new IllegalArgumentException();
    }

    /**
     * Retrieves the first zone associated with the tile that has a special power.
     *
     * @return The zone with a special power, or null if no such zone is found.
     */
    public Zone specialPowerZone() {
        for (Zone zone : tile.zones()) {
            if (zone.specialPower() != null) {
                return zone;
            }
        }
        return null; // Return null if no zone with a special power is found
    }

    /**
     * Retrieves all forest zones associated with the tile.
     *
     * @return A set containing all forest zones.
     */
    public Set<Zone.Forest> forestZones() {
        Set<Zone.Forest> forests = new HashSet<>();
        for (Zone zone : tile.zones()) {
            if (zone instanceof Zone.Forest forest) {
                forests.add(forest);
            }
        }
        return forests;
    }

    /**
     * Retrieves all meadow zones associated with the tile.
     *
     * @return A set containing all meadow zones.
     */
    public Set<Zone.Meadow> meadowZones() {
        Set<Zone.Meadow> meadows = new HashSet<>();
        for (Zone zone : tile.zones()) {
            if (zone instanceof Zone.Meadow meadow) {
                meadows.add(meadow);
            }
        }
        return meadows;
    }

    /**
     * Retrieves all river zones associated with the tile.
     *
     * @return A set containing all river zones.
     */
    public Set<Zone.River> riverZones() {
        Set<Zone.River> rivers = new HashSet<>();
        for (Zone zone : tile.zones()) {
            if (zone instanceof Zone.River river) {
                rivers.add(river);
            }
        }
        return rivers;
    }

    /**
     * Generates a set of potential occupants for the tile based on the available occupant kinds.
     *
     * @return A set containing potential occupants for the tile.
     */
    public Set<Occupant> potentialOccupants() {
        Set<Occupant> potentialOccupants = new HashSet<>();

        if (placer == null) {
            return potentialOccupants;
        }

        for (Zone zone : tile.zones()) {
            if (tile.sideZones().contains(zone)) {
                potentialOccupants.add(new Occupant(Occupant.Kind.PAWN, zone.id()));
            }
            if (zone instanceof Zone.River && !((Zone.River) zone).hasLake()) {
                potentialOccupants.add(new Occupant(Occupant.Kind.HUT, zone.id()));
            }
            if (zone instanceof Zone.Lake) {
                potentialOccupants.add(new Occupant(Occupant.Kind.HUT, zone.id()));
            }
        }

        return potentialOccupants;
    }

    /**
     * @param occupant to be added to the tile
     * @return A new placed tile instance with the specified occupant.
     * @throws IllegalArgumentException if the current tile already has an occupant assigned.
     */
    public PlacedTile withOccupant(Occupant occupant) {
        Preconditions.checkArgument(this.occupant == null);
        return new PlacedTile(tile, placer, rotation, pos, occupant);
    }

    /**
     * @return A new PlacedTile instance with no occupant.
     */
    public PlacedTile withNoOccupant() {

        return new PlacedTile(tile, placer, rotation, pos, null);
    }

    /**
     * Retrieves the ID of the zone occupied by an occupant of the specified kind, if present on the tile.
     *
     * @param occupantKind the kind of occupant to check for.
     * @return The ID of the zone occupied by an occupant.
     */
    public int idOfZoneOccupiedBy(Occupant.Kind occupantKind) {
        if (occupant != null && occupant.kind() == occupantKind) {
            return occupant.zoneId();
        }
        return -1;
    }
}

