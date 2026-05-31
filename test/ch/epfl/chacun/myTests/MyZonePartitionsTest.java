package ch.epfl.chacun.myTests;

import ch.epfl.chacun.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MyZonePartitionsTest {

    @Test
    void testBuilder() {
        Zone.Meadow zone1 = new Zone.Meadow(111, List.of(),null);
        Zone.Meadow zone2 = new Zone.Meadow(112,List.of(),null);

        Area<Zone> area1 = new Area<>(Set.of(zone1, zone2),List.of(),0);

        ZonePartition forests = new ZonePartition();
        ZonePartition meadows = new ZonePartition(Set.of(area1));
        ZonePartition rivers = new ZonePartition();
        ZonePartition riverSystems = new ZonePartition();
        ZonePartitions initial = new ZonePartitions(forests, meadows, rivers, riverSystems);
        ZonePartitions.Builder builder = new ZonePartitions.Builder(initial);

        assertTrue(builder.build().forests().areas().isEmpty());
        assertTrue(builder.build().rivers().areas().isEmpty());
        assertTrue(builder.build().riverSystems().areas().isEmpty());
        assertEquals(initial.meadows().areas(), builder.build().meadows().areas());
    }

    @Test
    void testAddTile() {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal(5600, Animal.Kind.MAMMOTH));

        Zone.Meadow myMeadow1 = new Zone.Meadow(560, animals, null);
        Zone.Forest myForest1 = new Zone.Forest(561, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver1 = new Zone.River(563, 0, new Zone.Lake(568, 1, null));
        Zone.Meadow myMeadow2 = new Zone.Meadow(562, List.of(), null);

        Area<Zone.Forest> forestArea = new Area<>(Set.of(myForest1), List.of(), 2);
        Area<Zone.Meadow> meadowArea = new Area<>(Set.of(myMeadow1), List.of(), 2);
        Area<Zone.Meadow> meadowArea2 = new Area<>(Set.of(myMeadow2), List.of(), 1);
        Area<Zone.River> riverArea = new Area<>(Set.of(myRiver1), List.of(), 1);
        Area<Zone.Water> riverSystemArea = new Area<>(Set.of(myRiver1, myRiver1.lake()), List.of(), 1);

        ZonePartition <Zone.Forest> forestZonePartition = new ZonePartition<>(Set.of(forestArea));
        ZonePartition <Zone.Meadow> meadowZonePartition = new ZonePartition<>(Set.of(meadowArea, meadowArea2));
        ZonePartition <Zone.River> riverZonePartition = new ZonePartition<>(Set.of(riverArea));
        ZonePartition <Zone.Water> riverSystemPartition = new ZonePartition<>(Set.of(riverSystemArea));

        Tile tile1 = new Tile(56, Tile.Kind.START, new TileSide.Meadow(myMeadow1), new TileSide.Forest(myForest1),
                new TileSide.Forest(myForest1), new TileSide.River(myMeadow1, myRiver1, myMeadow2));

        ZonePartitions.Builder builder = new ZonePartitions.Builder(ZonePartitions.EMPTY);
        builder.addTile(tile1);
        ZonePartitions builtPartition = builder.build();

        assertEquals(forestZonePartition, builtPartition.forests());
        assertEquals(meadowZonePartition, builtPartition.meadows());
        assertEquals(riverZonePartition, builtPartition.rivers());
        assertEquals(riverSystemPartition, builtPartition.riverSystems());
    }

    @Test
    void testConnectSides() {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal(5600, Animal.Kind.MAMMOTH));

        Zone.Meadow myMeadow1 = new Zone.Meadow(560, animals, null);
        Zone.Forest myForest1 = new Zone.Forest(561, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver1 = new Zone.River(563, 0, new Zone.Lake(568, 1, null));
        Zone.Meadow myMeadow2 = new Zone.Meadow(562, List.of(), null);

        Zone.Meadow myMeadow3 = new Zone.Meadow(570, List.of(), null);
        Zone.Forest myForest2 = new Zone.Forest(571, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver2 = new Zone.River(573, 0, new Zone.Lake(578, 1, null));
        Zone.Meadow myMeadow4 = new Zone.Meadow(572, List.of(), null);

        Area<Zone.Forest> forestArea1 = new Area<>(Set.of(myForest1), List.of(), 2);
        Area<Zone.Forest> forestArea2 = new Area<>(Set.of(myForest2), List.of(), 2);
        Area<Zone.Meadow> meadowArea1 = new Area<>(Set.of(myMeadow1), List.of(), 2);
        Area<Zone.Meadow> meadowArea2 = new Area<>(Set.of(myMeadow2), List.of(), 1);
        Area<Zone.Meadow> meadowArea3 = new Area<>(Set.of(myMeadow3), List.of(), 2);
        Area<Zone.Meadow> meadowArea4 = new Area<>(Set.of(myMeadow4), List.of(), 1);
        Area<Zone.River> riverArea1 = new Area<>(Set.of(myRiver1), List.of(), 1);
        Area<Zone.Water> riverSystemArea1 = new Area<>(Set.of(myRiver1, myRiver1.lake()), List.of(), 1);
        Area<Zone.River> riverArea2 = new Area<>(Set.of(myRiver2), List.of(), 1);
        Area<Zone.Water> riverSystemArea2 = new Area<>(Set.of(myRiver2, myRiver2.lake()), List.of(), 1);

        ZonePartition <Zone.Forest> forestZonePartition = new ZonePartition<>(Set.of(forestArea1, forestArea2));
        ZonePartition <Zone.Meadow> meadowZonePartition = new ZonePartition<>(Set.of(meadowArea1, meadowArea2, meadowArea3, meadowArea4));
        ZonePartition <Zone.River> riverZonePartition = new ZonePartition<>(Set.of(riverArea1, riverArea2));
        ZonePartition <Zone.Water> riverSystemPartition = new ZonePartition<>(Set.of(riverSystemArea1, riverSystemArea2));

        Tile tile1 = new Tile(56, Tile.Kind.START, new TileSide.Meadow(myMeadow1), new TileSide.Forest(myForest1),
                new TileSide.Forest(myForest1), new TileSide.River(myMeadow1, myRiver1, myMeadow2));

        Tile tile2 = new Tile(57, Tile.Kind.NORMAL, new TileSide.Meadow(myMeadow3), new TileSide.Forest(myForest2),
                new TileSide.Forest(myForest2), new TileSide.River(myMeadow3, myRiver2, myMeadow4));

        ZonePartitions partitions = new ZonePartitions(forestZonePartition, meadowZonePartition, riverZonePartition, riverSystemPartition);
        ZonePartitions.Builder builder = new ZonePartitions.Builder(partitions);
        ZonePartitions.Builder builder2 = new ZonePartitions.Builder(partitions);

        builder.connectSides(tile2.n(), tile1.n());
        ZonePartition resultMeadows = new ZonePartition(Set.of(new Area<Zone.Meadow>(Set.of(myMeadow1, myMeadow3), List.of(), 2),
                meadowArea2, meadowArea4));
        assertEquals(resultMeadows, builder.build().meadows());

        builder.connectSides(tile2.e(), tile1.e());
        ZonePartition resultForest1 = new ZonePartition(Set.of(new Area<Zone.Forest>(Set.of(myForest1, myForest2), List.of(), 2)));
        assertEquals(resultForest1, builder.build().forests());

        builder.connectSides(tile2.s(), tile1.s());
        ZonePartition resultForest2 = new ZonePartition(Set.of(new Area<Zone.Forest>(Set.of(myForest1, myForest2), List.of(), 0)));
        assertEquals(resultForest2, builder.build().forests());

        builder.connectSides(tile2.w(), tile1.w());
        ZonePartition resultRivers = new ZonePartition(Set.of(new Area<Zone.River>(Set.of(myRiver1, myRiver2), List.of(), 0)));
        ZonePartition resultRiversMeadows = new ZonePartition(Set.of(new Area<Zone.Meadow>(Set.of(myMeadow2, myMeadow4), List.of(), 0),
                new Area<Zone.Meadow>(Set.of(myMeadow1, myMeadow3), List.of(), 0)));
        assertEquals(resultRivers, builder.build().rivers());
        assertEquals(resultRiversMeadows, builder.build().meadows());

        builder2.connectSides(tile2.w(), tile1.w());
        ZonePartition resultRivers2 = new ZonePartition(Set.of(new Area<Zone.River>(Set.of(myRiver1, myRiver2), List.of(), 0)));
        ZonePartition resultRiversMeadows2 = new ZonePartition(Set.of(new Area<Zone.Meadow>(Set.of(myMeadow2, myMeadow4), List.of(), 0),
                new Area<Zone.Meadow>(Set.of(myMeadow1, myMeadow3), List.of(), 2)));
        assertEquals(resultRivers2, builder2.build().rivers());
        assertEquals(resultRiversMeadows2, builder2.build().meadows());

        assertThrows(IllegalArgumentException.class, () -> builder.connectSides(tile2.n(), tile1.e()));
    }

    @Test
    void testAddInitialOccupant() {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal(5600, Animal.Kind.MAMMOTH));

        Zone.Meadow myMeadow1 = new Zone.Meadow(560, animals, null);
        Zone.Forest myForest1 = new Zone.Forest(561, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver1 = new Zone.River(563, 0, new Zone.Lake(568, 1, null));
        Zone.Meadow myMeadow2 = new Zone.Meadow(562, List.of(), null);

        Zone.Meadow myMeadow3 = new Zone.Meadow(570, List.of(), null);
        Zone.Forest myForest2 = new Zone.Forest(571, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver2 = new Zone.River(573, 0, new Zone.Lake(578, 1, null));
        Zone.Meadow myMeadow4 = new Zone.Meadow(572, List.of(), null);

        Area<Zone.Forest> forestArea = new Area<>(Set.of(myForest1, myForest2), List.of(PlayerColor.RED), 2);
        Area<Zone.Meadow> meadowArea = new Area<>(Set.of(myMeadow1, myMeadow2, myMeadow3), List.of(), 2);
        Area<Zone.Meadow> meadowArea2 = new Area<>(Set.of(myMeadow4), List.of(), 1);
        Area<Zone.River> riverArea = new Area<>(Set.of(myRiver1), List.of(), 1);
        Area<Zone.River> riverArea2 = new Area<>(Set.of(myRiver2), List.of(), 1);
        Area<Zone.Water> riverSystemArea = new Area<>(Set.of(myRiver1, myRiver1.lake()), List.of(), 1);

        ZonePartition <Zone.Forest> forestZonePartition = new ZonePartition<>(Set.of(forestArea));
        ZonePartition <Zone.Meadow> meadowZonePartition = new ZonePartition<>(Set.of(meadowArea, meadowArea2));
        ZonePartition <Zone.River> riverZonePartition = new ZonePartition<>(Set.of(riverArea, riverArea2));
        ZonePartition <Zone.Water> riverSystemPartition = new ZonePartition<>(Set.of(riverSystemArea));

        ZonePartitions partitions = new ZonePartitions(forestZonePartition, meadowZonePartition, riverZonePartition, riverSystemPartition);
        ZonePartitions.Builder builder = new ZonePartitions.Builder(partitions);

        builder.addInitialOccupant(PlayerColor.RED, Occupant.Kind.PAWN, myMeadow1);
        builder.addInitialOccupant(PlayerColor.BLUE, Occupant.Kind.HUT, myRiver1.lake());
        assertEquals(List.of(PlayerColor.RED), builder.build().meadows().areaContaining(myMeadow1).occupants());
        assertEquals(List.of(PlayerColor.BLUE), builder.build().riverSystems().areaContaining(myRiver1.lake()).occupants());

        assertThrows(IllegalArgumentException.class, () -> builder.addInitialOccupant(PlayerColor.RED, Occupant.Kind.HUT, myRiver1));
        assertThrows(IllegalArgumentException.class, () -> builder.addInitialOccupant(PlayerColor.RED, Occupant.Kind.PAWN, myRiver1.lake()));
        assertThrows(IllegalArgumentException.class, () -> builder.addInitialOccupant(PlayerColor.RED, Occupant.Kind.HUT, myForest1));
    }

    @Test
    void testRemovePawn() {
        //pour special power du chaman
        //ne peut supprimer que un pion, pas une hutte

        Zone.Meadow myMeadow1 = new Zone.Meadow(560, List.of(), null);
        Zone.Meadow myMeadow2 = new Zone.Meadow(562, List.of(), null);
        Zone.Meadow myMeadow3 = new Zone.Meadow(570, List.of(), null);
        Zone.Meadow myMeadow4 = new Zone.Meadow(572, List.of(), null);
        Zone.Forest myForest1 = new Zone.Forest(561, Zone.Forest.Kind.WITH_MENHIR);
        Zone.Forest myForest2 = new Zone.Forest(571, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver1 = new Zone.River(563, 0, new Zone.Lake(568, 1, null));
        Zone.River myRiver2 = new Zone.River(573, 0, new Zone.Lake(578, 1, null));

        Area<Zone.Forest> forestArea = new Area<>(Set.of(myForest1, myForest2), List.of(PlayerColor.RED), 2);
        Area<Zone.Meadow> meadowArea = new Area<>(Set.of(myMeadow1, myMeadow2, myMeadow3), List.of(), 2);
        Area<Zone.Meadow> meadowArea2 = new Area<>(Set.of(myMeadow4), List.of(PlayerColor.BLUE), 1);
        Area<Zone.River> riverArea = new Area<>(Set.of(myRiver1), List.of(), 1);
        Area<Zone.River> riverArea2 = new Area<>(Set.of(myRiver2), List.of(), 1);
        Area<Zone.Water> riverSystemArea = new Area<>(Set.of(myRiver1, myRiver1.lake()), List.of(PlayerColor.BLUE), 1);

        ZonePartition <Zone.Forest> forestZonePartition = new ZonePartition<>(Set.of(forestArea));
        ZonePartition <Zone.Meadow> meadowZonePartition = new ZonePartition<>(Set.of(meadowArea, meadowArea2));
        ZonePartition <Zone.River> riverZonePartition = new ZonePartition<>(Set.of(riverArea, riverArea2));
        ZonePartition <Zone.Water> riverSystemPartition = new ZonePartition<>(Set.of(riverSystemArea));

        ZonePartitions partitions = new ZonePartitions(forestZonePartition, meadowZonePartition, riverZonePartition, riverSystemPartition);
        ZonePartitions.Builder builder = new ZonePartitions.Builder(partitions);
        builder.removePawn(PlayerColor.RED, myForest2);
        builder.addInitialOccupant(PlayerColor.GREEN, Occupant.Kind.PAWN, myForest2);
        assertEquals(List.of(PlayerColor.GREEN), builder.build().forests().areaContaining(myForest2).occupants());

        builder.removePawn(PlayerColor.BLUE, myMeadow4);
        assertTrue(builder.build().meadows().areaContaining(myMeadow4).occupants().isEmpty());
        assertThrows(IllegalArgumentException.class, () -> builder.removePawn(PlayerColor.BLUE, myForest2));
        assertThrows(IllegalArgumentException.class, () -> builder.removePawn(PlayerColor.BLUE, myMeadow1));
        assertThrows(IllegalArgumentException.class, () -> builder.removePawn(PlayerColor.BLUE, myRiver1.lake()));
    }

    @Test
    void testClearGatherers() {
        Zone.Meadow myMeadow1 = new Zone.Meadow(560, List.of(), null);
        Zone.Meadow myMeadow2 = new Zone.Meadow(562, List.of(), null);
        Zone.Forest myForest1 = new Zone.Forest(561, Zone.Forest.Kind.WITH_MENHIR);
        Zone.Forest myForest2 = new Zone.Forest(571, Zone.Forest.Kind.WITH_MUSHROOMS);
        Zone.Forest myForest3 = new Zone.Forest(564, Zone.Forest.Kind.PLAIN);
        Zone.Forest myForest4 = new Zone.Forest(574, Zone.Forest.Kind.PLAIN);
        Zone.River myRiver1 = new Zone.River(563, 0, new Zone.Lake(568, 1, null));

        Area<Zone.Forest> forestArea1 = new Area<>(Set.of(myForest1), List.of(PlayerColor.RED, PlayerColor.RED, PlayerColor.PURPLE), 2);
        Area<Zone.Forest> forestArea2 = new Area<>(Set.of(myForest2, myForest3), List.of(PlayerColor.GREEN), 2);
        Area<Zone.Forest> forestArea3 = new Area<>(Set.of(myForest4), List.of(), 2);
        Area<Zone.Meadow> meadowArea = new Area<>(Set.of(myMeadow1, myMeadow2), List.of(PlayerColor.RED, PlayerColor.BLUE), 2);
        Area<Zone.River> riverArea = new Area<>(Set.of(myRiver1), List.of(), 1);
        Area<Zone.Water> riverSystemArea = new Area<>(Set.of(myRiver1, myRiver1.lake()), List.of(PlayerColor.BLUE), 1);

        ZonePartition <Zone.Forest> forestZonePartition = new ZonePartition<>(Set.of(forestArea1, forestArea2, forestArea3));
        ZonePartition <Zone.Meadow> meadowZonePartition = new ZonePartition<>(Set.of(meadowArea));
        ZonePartition <Zone.River> riverZonePartition = new ZonePartition<>(Set.of(riverArea));
        ZonePartition <Zone.Water> riverSystemPartition = new ZonePartition<>(Set.of(riverSystemArea));

        ZonePartitions partitions = new ZonePartitions(forestZonePartition, meadowZonePartition, riverZonePartition, riverSystemPartition);
        ZonePartitions.Builder builder = new ZonePartitions.Builder(partitions);

        builder.clearGatherers(forestArea3);
        assertEquals(forestZonePartition, builder.build().forests());

        builder.clearGatherers(forestArea1);

        assertTrue(builder.build().forests().areaContaining(myForest1).occupants().isEmpty());
        assertEquals(List.of(PlayerColor.GREEN), builder.build().forests().areaContaining(myForest3).occupants());
        assertEquals(meadowZonePartition, builder.build().meadows());
    }

    @Test
    void testClearFishers() {
        Zone.Meadow myMeadow1 = new Zone.Meadow(560, List.of(), null);
        Zone.Meadow myMeadow2 = new Zone.Meadow(562, List.of(), null);
        Zone.Forest myForest1 = new Zone.Forest(561, Zone.Forest.Kind.WITH_MENHIR);
        Zone.Forest myForest2 = new Zone.Forest(571, Zone.Forest.Kind.WITH_MUSHROOMS);
        Zone.River myRiver1 = new Zone.River(563, 0, new Zone.Lake(568, 1, null));
        Zone.River myRiver2 = new Zone.River(573, 1, null);
        Zone.River myRiver3 = new Zone.River(583, 0, new Zone.Lake(578, 1, null));
        Zone.River myRiver4 = new Zone.River(593, 1, null);

        Area<Zone.Forest> forestArea1 = new Area<>(Set.of(myForest1, myForest2), List.of(PlayerColor.RED, PlayerColor.RED, PlayerColor.PURPLE), 2);
        Area<Zone.Meadow> meadowArea = new Area<>(Set.of(myMeadow1, myMeadow2), List.of(PlayerColor.BLUE, PlayerColor.BLUE), 2);
        Area<Zone.River> riverArea1 = new Area<>(Set.of(myRiver1), List.of(PlayerColor.BLUE, PlayerColor.BLUE, PlayerColor.GREEN), 1);
        Area<Zone.River> riverArea2 = new Area<>(Set.of(myRiver2), List.of(), 1);
        Area<Zone.River> riverArea3 = new Area<>(Set.of(myRiver3, myRiver4), List.of(PlayerColor.RED), 1);
        Area<Zone.Water> riverSystemArea = new Area<>(Set.of(myRiver1, myRiver1.lake()), List.of(PlayerColor.BLUE), 1);

        ZonePartition <Zone.Forest> forestZonePartition = new ZonePartition<>(Set.of(forestArea1));
        ZonePartition <Zone.Meadow> meadowZonePartition = new ZonePartition<>(Set.of(meadowArea));
        ZonePartition <Zone.River> riverZonePartition = new ZonePartition<>(Set.of(riverArea1, riverArea2, riverArea3));
        ZonePartition <Zone.Water> riverSystemPartition = new ZonePartition<>(Set.of(riverSystemArea));

        ZonePartitions partitions = new ZonePartitions(forestZonePartition, meadowZonePartition, riverZonePartition, riverSystemPartition);
        ZonePartitions.Builder builder = new ZonePartitions.Builder(partitions);

        builder.clearFishers(riverArea2);
        assertEquals(riverZonePartition, builder.build().rivers());

        builder.clearFishers(riverArea1);

        assertTrue(builder.build().rivers().areaContaining(myRiver1).occupants().isEmpty());
        assertEquals(List.of(PlayerColor.RED), builder.build().rivers().areaContaining(myRiver3).occupants());
        assertEquals(meadowZonePartition, builder.build().meadows());
        assertEquals(forestZonePartition, builder.build().forests());
    }
}
