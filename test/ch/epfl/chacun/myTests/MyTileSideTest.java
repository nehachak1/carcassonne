package ch.epfl.chacun.myTests;

import ch.epfl.chacun.Animal;
import ch.epfl.chacun.TileSide;
import ch.epfl.chacun.Zone;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MyTileSideTest {
    @Test
    void testForestZones() {
        Zone.Forest forest = new Zone.Forest(110, Zone.Forest.Kind.PLAIN);
        TileSide.Forest forestTileSide = new TileSide.Forest(forest);

        List<Zone> zones = forestTileSide.zones();

        assertEquals(1, zones.size());
        assertTrue(zones.contains(forest));
    }

    @Test
    void testMeadowZones() {
        Animal animal = new Animal(1110, Animal.Kind.TIGER);
        Animal animal2 = new Animal(1111, Animal.Kind.MAMMOTH);
        ArrayList <Animal> animals = new ArrayList<>(Arrays.asList(animal,animal2));
        Zone.Meadow meadow = new Zone.Meadow(111,animals,null);
        TileSide.Meadow meadowTileSide = new TileSide.Meadow(meadow);

        List<Zone> zones = meadowTileSide.zones();

        assertEquals(1, zones.size());
        assertTrue(zones.contains(meadow));
    }

    @Test
    void testRiverZones() {
        Animal animal = new Animal(1120, Animal.Kind.TIGER);
        Animal animal2 = new Animal(1121, Animal.Kind.MAMMOTH);
        Animal animal3 = new Animal(1140, Animal.Kind.DEER);
        Animal animal4 = new Animal(1141, Animal.Kind.AUROCHS);
        ArrayList <Animal> animals = new ArrayList<>(Arrays.asList(animal,animal2));
        ArrayList <Animal> animals2 = new ArrayList<>(Arrays.asList(animal3, animal4));
        Zone.Meadow meadow1 = new Zone.Meadow(112,animals,null);
        Zone.River river = new Zone.River(113,2,null);
        Zone.Meadow meadow2 = new Zone.Meadow(114,animals2, Zone.SpecialPower.WILD_FIRE);
        TileSide.River riverTileSide = new TileSide.River(meadow1, river, meadow2);

        List<Zone> zones = riverTileSide.zones();

        assertEquals(3, zones.size());
        assertTrue(zones.contains(meadow1));
        assertTrue(zones.contains(river));
        assertTrue(zones.contains(meadow2));
    }
}

