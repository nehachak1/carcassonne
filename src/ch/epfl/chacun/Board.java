package ch.epfl.chacun;
import java.util.*;

public class Board {
    private final PlacedTile[] placedTiles;
    private final int[] tileIndices;
    private final ZonePartitions zonePartitions;
    private final Set<Animal> cancelledAnimals;

    public static final int REACH = 12;
    public static final Board EMPTY = new Board(
            new PlacedTile[625],
            new int[0],
            ZonePartitions.EMPTY,
            Set.of()
    );

    private Board(PlacedTile[] placedTiles, int[] tileIndices, ZonePartitions zonePartitions, Set<Animal> cancelledAnimals) {
        this.placedTiles = placedTiles;
        this.tileIndices = tileIndices;
        this.zonePartitions = Objects.requireNonNull(zonePartitions);
        this.cancelledAnimals = Set.copyOf(cancelledAnimals);
    }

    public PlacedTile tileAt(Pos pos) {
        Preconditions.checkArgument(pos != null);
        int index = pos.x() + pos.y() * (2 * REACH + 1) + REACH;
        if (index < 0 || index >= placedTiles.length) {
            return null;
        }
        return placedTiles[index];
    }

    public PlacedTile tileWithId(int tileId) {
        Preconditions.checkArgument(tileId >= 0 && tileId < placedTiles.length);
        for (int i = 0; i < placedTiles.length; i++) {
            if (placedTiles[i] != null && placedTiles[i].id() == tileId) {
                return placedTiles[i];
            }
        }
        throw new IllegalArgumentException();
    }

    public Set<Animal> cancelledAnimals() {
        return Set.copyOf(cancelledAnimals);
    }

    public Set<Occupant> occupants() {
        Set<Occupant> allOccupants = new HashSet<>();
        for (PlacedTile placedTile : placedTiles) {
            if (placedTile != null && placedTile.occupant() != null) {
                allOccupants.add(placedTile.occupant());
            }
        }
        return allOccupants;
    }

    public Area<Zone.Forest> forestArea(Zone.Forest forest) {
        for (PlacedTile placedTile : placedTiles) {
            if (placedTile != null && placedTile.forestZones().contains(forest)) {
                return zonePartitions.forests().areaContaining(forest);
            }
        }
        throw new IllegalArgumentException();
    }

    public Area<Zone.Meadow> meadowArea(Zone.Meadow meadow) {
        for (PlacedTile placedTile : placedTiles) {
            if (placedTile != null && placedTile.meadowZones().contains(meadow)) {
                return zonePartitions.meadows().areaContaining(meadow);
            }
        }
        throw new IllegalArgumentException();
    }

    public Area<Zone.River> riverArea(Zone.River riverZone) {
        for (PlacedTile placedTile : placedTiles) {
            if (placedTile != null && placedTile.riverZones().contains(riverZone)) {
                return zonePartitions.rivers().areaContaining(riverZone);
            }
        }
        throw new IllegalArgumentException();
    }

    public Area<Zone.Water> riverSystemArea(Zone.Water water) {
        for (PlacedTile placedTile : placedTiles) {
            if (placedTile != null && (placedTile.riverZones().contains(water) ||
                    placedTile.tile().zones().contains(water))) {
                return zonePartitions.riverSystems().areaContaining(water);
            }
        }
        throw new IllegalArgumentException();
    }

    public Set<Area<Zone.Meadow>> meadowAreas() {
        return zonePartitions.meadows().areas();
    }

    public Set<Area<Zone.Water>> riverSystemAreas() {
        return zonePartitions.riverSystems().areas();
    }

    public Area<Zone.Meadow> adjacentMeadow(Pos pos, Zone.Meadow meadowZone) {
        Preconditions.checkArgument(pos != null);
        Preconditions.checkArgument(meadowZone != null);
        PlacedTile tile = tileAt(pos);
        if (tile != null && tile.meadowZones().contains(meadowZone)) {
            return zonePartitions.meadows().areaContaining(meadowZone);
        }
        throw new IllegalArgumentException();
    }

    public int occupantCount(PlayerColor player, Occupant.Kind occupantKind) {

        Preconditions.checkArgument(player != null);
        Preconditions.checkArgument(occupantKind != null);

        int count = 0;
        for (PlacedTile placedTile : placedTiles) {
            if (placedTile != null && placedTile.placer() == player && placedTile.occupant() != null
                    && placedTile.occupant().kind() == occupantKind) {
                count++;
            }
        }
        return count;
    }
}
