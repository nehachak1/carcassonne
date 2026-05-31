package ch.epfl.chacun.myTests;

import ch.epfl.chacun.Animal;
import ch.epfl.chacun.Tile;
import ch.epfl.chacun.TileSide;
import ch.epfl.chacun.Zone;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MyTileTest {
    @Test
    void testSides() {
        TileSide n = new TileSide.Forest(new Zone.Forest(110, Zone.Forest.Kind.PLAIN));
        Animal animal = new Animal(1110, Animal.Kind.TIGER);
        Animal animal2 = new Animal(1111, Animal.Kind.MAMMOTH);
        ArrayList <Animal> animals = new ArrayList<>(Arrays.asList(animal,animal2));
        TileSide e = new TileSide.Meadow(new Zone.Meadow(110,animals,null));
        TileSide s = new TileSide.River((new Zone.Meadow(110,animals,null)),(new Zone.River(111,2,null)), new Zone.Meadow(112,animals,null));
        TileSide w = new TileSide.Forest(new Zone.Forest(110,Zone.Forest.Kind.WITH_MENHIR));

        Tile tile = new Tile(1, Tile.Kind.NORMAL, n, e, s, w);

        List<TileSide> sides = tile.sides();

        assertEquals(4, sides.size());
        assertTrue(sides.contains(n));
        assertTrue(sides.contains(e));
        assertTrue(sides.contains(s));
        assertTrue(sides.contains(w));
    }

    @Test
    void testSideZones() {
        Zone.Forest forestZone = new Zone.Forest(110, Zone.Forest.Kind.PLAIN);
        TileSide forestSide = new TileSide.Forest(forestZone);
        Animal animal = new Animal(1110, Animal.Kind.TIGER);
        Animal animal2 = new Animal(1111, Animal.Kind.MAMMOTH);
        ArrayList<Animal> animals = new ArrayList<>(Arrays.asList(animal,animal2));
        Zone.Meadow meadowZone = new Zone.Meadow(111,animals,null);
        TileSide meadowSide = new TileSide.Meadow(meadowZone);

        Zone.River riverZone1 = new Zone.River(110,2,null);
        Zone.Meadow meadowZone1 = new Zone.Meadow(110,animals,null);
        Zone.Meadow meadowZone2 = new Zone.Meadow(112,animals,null);

        TileSide riverSide = new TileSide.River(meadowZone1, riverZone1, meadowZone2);

        Tile tile = new Tile(1, Tile.Kind.NORMAL, forestSide, meadowSide, riverSide, forestSide);

        Set<Zone> expectedSideZones = new HashSet<>(Arrays.asList(forestZone,meadowZone,riverZone1,meadowZone1,meadowZone2));

        assertEquals(expectedSideZones, tile.sideZones());
    }

    @Test
    void testZones() {
        Zone.Forest forestZone1 = new Zone.Forest(110, Zone.Forest.Kind.PLAIN);
        Zone.Forest forestZone2 = new Zone.Forest(110, Zone.Forest.Kind.WITH_MENHIR);
        TileSide forestSide1 = new TileSide.Forest(forestZone1);
        TileSide forestSide2 = new TileSide.Forest(forestZone2);

        Animal animal = new Animal(1110, Animal.Kind.TIGER);
        Animal animal2 = new Animal(1111, Animal.Kind.MAMMOTH);
        ArrayList<Animal> animals = new ArrayList<>(Arrays.asList(animal,animal2));
        Zone.Meadow meadowZone = new Zone.Meadow(111,animals,null);
        TileSide meadowSide = new TileSide.Meadow(meadowZone);

        Zone.Meadow meadowZone1 = new Zone.Meadow(110,animals,null);
        Zone.Meadow meadowZone2 = new Zone.Meadow(112,animals,null);

        Zone.River riverZone1 = new Zone.River(111,2,null);
        TileSide riverSide = new TileSide.River(meadowZone1, riverZone1, meadowZone2);


        Tile tile = new Tile(1, Tile.Kind.NORMAL, forestSide1, meadowSide, riverSide, forestSide2);


        Set<Zone> expectedZones = new HashSet<>(Arrays.asList(forestZone1,forestZone2,meadowZone,riverZone1,meadowZone1,meadowZone2));

        assertEquals(expectedZones, tile.zones());
    }
}

