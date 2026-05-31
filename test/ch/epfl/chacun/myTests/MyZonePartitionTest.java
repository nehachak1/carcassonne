package ch.epfl.chacun.myTests;
import ch.epfl.chacun.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static ch.epfl.chacun.PlayerColor.*;
import static org.junit.jupiter.api.Assertions.*;

public class MyZonePartitionTest {

    @Test
    void areaContaining() {
        Zone.Meadow zone1 = new Zone.Meadow(111, List.of(),null);
        Zone.Meadow zone2 = new Zone.Meadow(112,List.of(),null);
        Zone.Meadow zone3 = new Zone.Meadow(113,List.of(),null);

        Area<Zone> area1 = new Area<>(Set.of(zone1),List.of(),0);
        Area<Zone> area2 = new Area<>(Set.of(zone2),List.of(),0);

        ZonePartition<Zone> zonePartition = new ZonePartition<>(Set.of(area1, area2));

        assertEquals(area1, zonePartition.areaContaining(zone1));

        assertEquals(area2, zonePartition.areaContaining(zone2));

        assertThrows(IllegalArgumentException.class, () -> zonePartition.areaContaining(zone3));
    }

    @Test
    void testAddSingleton() {
        Zone.Meadow zone1 = new Zone.Meadow(111, List.of(),null);
        Zone.Meadow zone2 = new Zone.Meadow(112,List.of(),null);
        Zone.Meadow zone3 = new Zone.Meadow(113,List.of(),null);

        Area<Zone> area1 = new Area<>(Set.of(zone1),List.of(PlayerColor.RED),0);
        Area<Zone> area2 = new Area<>(Set.of(zone2),List.of(),0);

        ZonePartition<Zone> zonePartition = new ZonePartition<>(Set.of(area1, area2));
        ZonePartition<Zone> emptyZonePartition = new ZonePartition<>();

        ZonePartition.Builder builder = new ZonePartition.Builder(zonePartition);
        builder.addSingleton(zone3, 4);
        assertEquals(new Area<Zone>(Set.of(zone3), List.of(), 4), builder.build().areaContaining(zone3));

        ZonePartition.Builder builder2 = new ZonePartition.Builder(emptyZonePartition);
        builder2.addSingleton(zone3, 4);
        assertEquals(Set.of(new Area<Zone>(Set.of(zone3), List.of(), 4)), builder2.build().areas());}

    @Test
    public void testAddInitialOccupant() {
        Zone.Meadow zone1 = new Zone.Meadow(111, List.of(),null);
        Zone.Meadow zone2 = new Zone.Meadow(112,List.of(),null);
        Zone.Meadow zone3 = new Zone.Meadow(113,List.of(),null);
        Zone.Meadow zone4 = new Zone.Meadow(114,List.of(),null);

        Area<Zone> area1 = new Area<>(Set.of(zone1, zone2),List.of(PlayerColor.RED),0);
        Area<Zone> area2 = new Area<>(Set.of(zone3),List.of(),0);

        ZonePartition<Zone> zonePartition = new ZonePartition<>(Set.of(area1, area2));
        ZonePartition.Builder builder = new ZonePartition.Builder(zonePartition);
        assertThrows(IllegalArgumentException.class, () -> builder.addInitialOccupant(zone1, BLUE));
        assertThrows(IllegalArgumentException.class, () -> builder.addInitialOccupant(zone4, BLUE));
        builder.addInitialOccupant(zone3, BLUE);
        assertEquals(BLUE, builder.build().areaContaining(zone3).occupants().getFirst());
    }

    @Test
    public void testRemoveOccupant() {
        Zone.Meadow zone1 = new Zone.Meadow(111, List.of(),null);
        Zone.Meadow zone2 = new Zone.Meadow(112,List.of(),null);
        Zone.Meadow zone3 = new Zone.Meadow(113,List.of(),null);
        Zone.Meadow zone4 = new Zone.Meadow(114,List.of(),null);

        Area<Zone> area1 = new Area<>(Set.of(zone1, zone2),List.of(PlayerColor.RED, PlayerColor.PURPLE, GREEN),0);
        Area<Zone> area2 = new Area<>(Set.of(zone3),List.of(),0);

        ZonePartition<Zone> zonePartition = new ZonePartition<>(Set.of(area1, area2));
        ZonePartition.Builder builder = new ZonePartition.Builder(zonePartition);
        assertThrows(IllegalArgumentException.class, () -> builder.removeOccupant(zone3, BLUE));
        assertThrows(IllegalArgumentException.class, () -> builder.removeOccupant(zone2, BLUE));
        assertThrows(IllegalArgumentException.class, () -> builder.removeOccupant(zone4, BLUE));
        builder.removeOccupant(zone1, RED);
        assertEquals(List.of(GREEN, PURPLE), builder.build().areaContaining(zone2).occupants());
    }

    @Test
    public void testRemoveAllOccupantsOf() {
        Zone.Meadow zone1 = new Zone.Meadow(111, List.of(),null);
        Zone.Meadow zone2 = new Zone.Meadow(112,List.of(),null);
        Zone.Meadow zone3 = new Zone.Meadow(113,List.of(),null);
        Zone.Meadow zone4 = new Zone.Meadow(114,List.of(),null);

        Area<Zone> area1 = new Area<>(Set.of(zone1, zone2),List.of(PlayerColor.RED, PlayerColor.PURPLE, GREEN),0);
        Area<Zone> area2 = new Area<>(Set.of(zone3),List.of(),0);
        Area<Zone> area3 = new Area<>(Set.of(zone4), List.of(), 0);

        ZonePartition<Zone> zonePartition = new ZonePartition<>(Set.of(area1, area2));
        ZonePartition.Builder builder = new ZonePartition.Builder(zonePartition);
        assertThrows(IllegalArgumentException.class, () -> builder.removeAllOccupantsOf(area3));
        builder.removeAllOccupantsOf(area2);
        assertEquals(List.of(), builder.build().areaContaining(zone3).occupants());
        assertEquals(List.of(RED, GREEN,PURPLE), builder.build().areaContaining(zone1).occupants());
        builder.removeAllOccupantsOf(area1);
        assertEquals(area1.withoutOccupants(), builder.build().areaContaining(zone1));
    }

    @Test
    public void testUnion() {
        Zone.Forest zone1 = new Zone.Forest(111, Zone.Forest.Kind.WITH_MENHIR);
        Zone.Forest zone2 = new Zone.Forest(112, Zone.Forest.Kind.WITH_MENHIR);
        Zone.Forest zone3 = new Zone.Forest(113, Zone.Forest.Kind.WITH_MENHIR);
        Zone.Forest zone4 = new Zone.Forest(114, Zone.Forest.Kind.WITH_MENHIR);

        Area<Zone> area1 = new Area<>(Set.of(zone1, zone2),List.of(PlayerColor.RED, PlayerColor.PURPLE, GREEN),8);
        Area<Zone> area2 = new Area<>(Set.of(zone3),List.of(GREEN),4);

        ZonePartition<Zone> zonePartition = new ZonePartition<>(Set.of(area1, area2));
        ZonePartition.Builder builder = new ZonePartition.Builder(zonePartition);

        assertThrows(IllegalArgumentException.class, () -> builder.union(zone1, zone4));

        builder.union(zone1, zone3);
        assertEquals(Set.of(new Area<Zone>(Set.of(zone1, zone2, zone3), List.of(RED, GREEN, GREEN, PURPLE), 10)), builder.build().areas());
        builder.union(zone1, zone2);
        assertEquals(Set.of(new Area<Zone>(Set.of(zone1, zone2, zone3), List.of(RED, GREEN, GREEN, PURPLE), 8)), builder.build().areas());
    }

    @Test
    public void testBuild() {
        ZonePartition<Zone> emptyZonePartition = new ZonePartition<>();
        ZonePartition.Builder emptyBuilder = new ZonePartition.Builder(emptyZonePartition);
        assertEquals(emptyZonePartition, emptyBuilder.build());

        Zone.Forest zone1 = new Zone.Forest(111, Zone.Forest.Kind.WITH_MENHIR);
        Zone.Forest zone2 = new Zone.Forest(112, Zone.Forest.Kind.WITH_MENHIR);

        Area<Zone> area1 = new Area<>(Set.of(zone1),List.of(GREEN),4);
        Area<Zone> area2 = new Area<>(Set.of(zone2),List.of(RED),4);

        ZonePartition<Zone> emptyZonePartition2 = new ZonePartition<>();
        ZonePartition.Builder emptyBuilder2 = new ZonePartition.Builder(emptyZonePartition2);
        emptyBuilder2.addSingleton(zone1, 4);
        emptyBuilder2.addInitialOccupant(zone1, GREEN);
        emptyBuilder2.addSingleton(zone2, 4);
        emptyBuilder2.addInitialOccupant(zone2, RED);
        assertEquals(Set.of(area2, area1), emptyBuilder2.build().areas());
        emptyBuilder2.union(zone1, zone2);
        assertEquals(new ZonePartition<Zone>(Set.of(new Area<Zone>(Set.of(zone1, zone2), List.of(RED, GREEN), 6))), emptyBuilder2.build());
    }
}
