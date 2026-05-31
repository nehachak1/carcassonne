package ch.epfl.chacun.myTests;

import ch.epfl.chacun.*;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class MyPlacedTileTest {
    Animal animal = new Animal(1110, Animal.Kind.TIGER);
    Animal animal2 = new Animal(1111, Animal.Kind.MAMMOTH);
    Animal animal3 = new Animal(1140, Animal.Kind.DEER);
    Animal animal4 = new Animal(1141, Animal.Kind.AUROCHS);
    ArrayList<Animal> animals = new ArrayList<>(Arrays.asList(animal,animal2));
    ArrayList <Animal> animals2 = new ArrayList<>(Arrays.asList(animal3, animal4));

    Zone.Meadow meadow = new Zone.Meadow(111,animals,null);
    Zone.Meadow meadow1 = new Zone.Meadow(112,animals,null);
    Zone.Meadow meadow2 = new Zone.Meadow(114,animals2, Zone.SpecialPower.WILD_FIRE);
    Zone.River river = new Zone.River(113,2,null);
    Zone.Forest forest = new Zone.Forest(110, Zone.Forest.Kind.PLAIN);
    Zone.Forest forest2 = new Zone.Forest(115, Zone.Forest.Kind.WITH_MENHIR);


    TileSide.Meadow meadowTileSide = new TileSide.Meadow(meadow);

    TileSide.Forest forestTileSide = new TileSide.Forest(forest);
    TileSide.River riverTileSide = new TileSide.River(meadow1, river, meadow2);

    TileSide.Forest forestTileSide2 = new TileSide.Forest(forest2);

    Tile tile = new Tile(1, Tile.Kind.NORMAL, meadowTileSide,forestTileSide,riverTileSide,forestTileSide2);
    PlacedTile placedTile = new PlacedTile(tile, PlayerColor.RED, Rotation.NONE, new Pos(0, 0));
    PlacedTile placedTileWithoutPlacer = new PlacedTile(tile, null, Rotation.NONE, new Pos(0, 0));
    PlacedTile placedTileWithoutOccupant = new PlacedTile(tile, PlayerColor.RED, Rotation.NONE, new Pos(0, 0));

    @Test
    void id() {
        assertEquals(1, placedTile.id());
    }

    @Test
    void kind() {
        assertEquals(Tile.Kind.NORMAL, placedTile.kind());
    }

    @Test
    void side() {
        assertEquals(tile.n(), placedTile.side(Direction.N));
        assertEquals(tile.e(), placedTile.side(Direction.E));
        assertEquals(tile.s(), placedTile.side(Direction.S));
        assertEquals(tile.w(), placedTile.side(Direction.W));
    }

    @Test
    void zoneWithId() {
        assertEquals(forest, placedTile.zoneWithId(110));
        assertEquals(meadow, placedTile.zoneWithId(111));
    }
    @Test
    void specialPowerZone() {
        assertEquals(meadow2, placedTile.specialPowerZone());
    }


    @Test
    void forestZones() {
        Set<Zone.Forest> forestZones = new HashSet<>();
        forestZones.add(forest);
        forestZones.add(forest2);
        assertEquals(forestZones, placedTile.forestZones());
    }

    @Test
    void meadowZones() {
        Set<Zone.Meadow> meadowZones = new HashSet<>();
        meadowZones.add(meadow);
        meadowZones.add(meadow1);
        meadowZones.add(meadow2);
        assertEquals(meadowZones, placedTile.meadowZones());
    }

    @Test
    void riverZones() {
        Set<Zone.River> riverZones = new HashSet<>();
        riverZones.add(river);
        assertEquals(riverZones, placedTile.riverZones());
    }

    @Test
    void potentialOccupants() {
        Set<Occupant> WithPlacer = placedTile.potentialOccupants();
        Set<Occupant> WithoutPlacer = placedTileWithoutPlacer.potentialOccupants();

        assertEquals(7, WithPlacer.size());
        assertTrue(WithoutPlacer.isEmpty());
    }

    @Test
    void withOccupant() {
        Occupant validOccupant = new Occupant(Occupant.Kind.PAWN, 1);
        PlacedTile updatedTile = placedTileWithoutOccupant.withOccupant(validOccupant);
        assertEquals(validOccupant, updatedTile.occupant());
    }

    @Test
    void withNoOccupant() {
        assertNull(placedTileWithoutOccupant.occupant());
    }

    @Test
    void idOfZoneOccupiedBy() {
        Occupant occupant = new Occupant(Occupant.Kind.HUT, 1);
        PlacedTile placedTile = new PlacedTile(tile, PlayerColor.RED, Rotation.NONE, new Pos(0, 0), occupant);
        assertEquals(1, placedTile.idOfZoneOccupiedBy(Occupant.Kind.HUT));
        assertEquals(-1, placedTile.idOfZoneOccupiedBy(Occupant.Kind.PAWN));
    }

    @Test
    void tile() {
        assertEquals(Tile.Kind.NORMAL, placedTile.kind());
    }

    @Test
    void placer() {
        assertEquals(PlayerColor.RED, placedTile.placer());
    }

    @Test
    void rotation() {
        PlacedTile placedTile = new PlacedTile(tile, PlayerColor.RED, Rotation.RIGHT, new Pos(0, 0));
        assertEquals(Rotation.RIGHT, placedTile.rotation());
    }

    @Test
    void pos() {
        PlacedTile placedTile = new PlacedTile(tile, PlayerColor.RED, Rotation.NONE, new Pos(2, 3));
        assertEquals(new Pos(2, 3), placedTile.pos());
    }

    @Test
    void occupant() {
        Occupant occupant = new Occupant(Occupant.Kind.PAWN, 1);
        PlacedTile updatedTile = placedTileWithoutOccupant.withOccupant(occupant);
        assertEquals(occupant, updatedTile.occupant());

        PlacedTile tileWithoutOccupant = placedTile.withNoOccupant();
        assertNull(tileWithoutOccupant.occupant());
    }
}