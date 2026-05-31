package ch.epfl.chacun.myTests;

import ch.epfl.chacun.*;
import org.junit.jupiter.api.Test;

import java.util.*;

import static ch.epfl.chacun.PlayerColor.*;
import static org.junit.jupiter.api.Assertions.*;

class MyAreaTest {
    @Test
    void areaTest() {
        Zone.Meadow zone1 = new Zone.Meadow(111, List.of(),null);
        List<PlayerColor> list = Collections.unmodifiableList(List.of(GREEN, RED, PURPLE, YELLOW, RED));
        assertThrows(IllegalArgumentException.class, () -> new Area<Zone>(Set.of(zone1), List.of(), -1));
        assertEquals(List.of(PlayerColor.RED, PlayerColor.RED, GREEN, YELLOW, PURPLE),
                new Area<Zone>(Set.of(zone1), list, 2).occupants());
    }

    @Test
    void hasMenhir() {
        Zone.Forest forestWithMenhir = new Zone.Forest(115, Zone.Forest.Kind.WITH_MENHIR);
        Area<Zone.Forest> forestAreaWithMenhir = new Area<>(Set.of(forestWithMenhir),List.of(), 0);

        Zone.Forest forestWithoutMenhir = new Zone.Forest(114, Zone.Forest.Kind.WITH_MUSHROOMS);
        Area<Zone.Forest> forestAreaWithoutMenhir = new Area<>(Set.of(forestWithoutMenhir), List.of(), 0);
        Area<Zone.Forest> forestAreaWithMenhir2 = new Area<>(Set.of(forestWithoutMenhir, forestWithMenhir),List.of(), 0);

        assertTrue(Area.hasMenhir(forestAreaWithMenhir));
        assertTrue(Area.hasMenhir(forestAreaWithMenhir2));
        assertFalse(Area.hasMenhir(forestAreaWithoutMenhir));
    }

    @Test
    void mushroomGroupCount() {

        Zone.Forest zoneWithMushrooms1 = new Zone.Forest(115, Zone.Forest.Kind.WITH_MUSHROOMS);
        Zone.Forest zoneWithMushrooms2 = new Zone.Forest(114, Zone.Forest.Kind.WITH_MUSHROOMS);

        Zone.Forest zoneWithoutMushrooms = new Zone.Forest(113, Zone.Forest.Kind.WITH_MENHIR);


        Area<Zone.Forest> forestAreaWithMushrooms = new Area<>(Set.of(zoneWithMushrooms1, zoneWithMushrooms2), List.of(), 0);

        Area<Zone.Forest> forestAreaWithOneMushroom = new Area<>(Set.of(zoneWithoutMushrooms, zoneWithMushrooms2), List.of(), 0);

        Area<Zone.Forest> forestAreaWithoutMushrooms = new Area<>(Set.of(zoneWithoutMushrooms), List.of(), 0);

        assertEquals(2, Area.mushroomGroupCount(forestAreaWithMushrooms));

        assertEquals(0, Area.mushroomGroupCount(forestAreaWithoutMushrooms));

        assertEquals(1, Area.mushroomGroupCount(forestAreaWithOneMushroom));
    }

    @Test
    void animals() {
        Animal animal = new Animal(1110, Animal.Kind.TIGER);
        Animal animal2 = new Animal(1111, Animal.Kind.MAMMOTH);
        Animal animal3 = new Animal(1112, Animal.Kind.AUROCHS);
        ArrayList<Animal> animals = new ArrayList<>(List.of(animal,animal3));
        ArrayList<Animal> animals1 = new ArrayList<>(Arrays.asList(animal,animal2));
        Zone.Meadow zoneWithAnimals1 = new Zone.Meadow(111,animals,null);
        Zone.Meadow zoneWithAnimals2 = new Zone.Meadow(112, animals1,null);
        Zone.Meadow zoneWithoutAnimals = new Zone.Meadow(113, new ArrayList<>(),null);

        Set<Animal> cancelledAnimals = new HashSet<>();
        cancelledAnimals.add(animal3);

        Area<Zone.Meadow> meadowAreaWithAnimals = new Area<>(Set.of(zoneWithAnimals1, zoneWithAnimals2), List.of(), 0);
        Area<Zone.Meadow> meadowAreaWithoutAnimals = new Area<>(Set.of(zoneWithoutAnimals), List.of(), 0);

        Set<Animal> expectedAnimalsCancelled = new HashSet<>();
        expectedAnimalsCancelled.add(animal);
        expectedAnimalsCancelled.add(animal2);
        assertEquals(expectedAnimalsCancelled, Area.animals(meadowAreaWithAnimals, cancelledAnimals));
        assertEquals(Collections.emptySet(), Area.animals(meadowAreaWithoutAnimals, cancelledAnimals));

    }

    @Test
    void riverFishCount() {
        Zone.River river1 = new Zone.River(111,5,null);
        Zone.River river2 = new Zone.River(112,3,new Zone.Lake(114, 10,null));
        Zone.River river3 = new Zone.River(113,0,new Zone.Lake(115, 7,null));
        Zone.River river4 = new Zone.River(114,5,null);
        Zone.River river5 = new Zone.River(115,5,null);
        Zone.River river6 = new Zone.River(116,0,new Zone.Lake(115, 7,null));
        Zone.River river7 = new Zone.River(116,0,new Zone.Lake(116, 0,null));

        Area<Zone.River> riverAreaWithoutLake = new Area<>(Set.of(river1, river4, river5), List.of(), 0);
        Area<Zone.River> riverAreaWithLake = new Area<>(Set.of(river2, river3, river6), List.of(), 0);
        Area<Zone.River> riverAreaWithoutFish = new Area<>(Set.of(river7), List.of(), 0);

        assertEquals(15, Area.riverFishCount(riverAreaWithoutLake));
        assertEquals(20, Area.riverFishCount(riverAreaWithLake));
        assertEquals(0, Area.riverFishCount(riverAreaWithoutFish));
    }

    @Test
    void riverSystemFishCount() {
        Zone.Water riverZone1 = new Zone.River(111,5,null);
        Zone.Water riverZone2 = new Zone.River(112,3, null);
        Zone.Water lakeZone1 = new Zone.Lake(114, 10,null);
        Zone.Water lakeZone2 = new Zone.Lake(115, 7,null);
        Zone.Water lakeZone4 = new Zone.Lake(115, 0,null);

        Area<Zone.Water> riverWithoutLake = new Area<>(Set.of(riverZone1, riverZone2), List.of(), 0);
        Area<Zone.Water> riverWithLake = new Area<>(Set.of(lakeZone1, lakeZone2), List.of(), 0);
        Area<Zone.Water> riverWithoutFish = new Area<>(Set.of(lakeZone4), List.of(), 0);

        assertEquals(8, Area.riverSystemFishCount(riverWithoutLake));
        assertEquals(17, Area.riverSystemFishCount(riverWithLake));
        assertEquals(0, Area.riverSystemFishCount(riverWithoutFish));
    }

    @Test
    void lakeCount() {
        Zone.Water riverZone1 = new Zone.River(111,0,null);
        Zone.Water riverZone2 = new Zone.River(112,0, null);
        Zone.Water.Lake lakeZone1 = new Zone.Lake(114, 0,null);
        Zone.Water.Lake lakeZone2 = new Zone.Lake(115, 0,null);


        Area<Zone.Water> riverSystemAreaWithoutLake = new Area<>(Set.of(riverZone1, riverZone2), List.of(), 0);


        Area<Zone.Water> riverSystemAreaWithLake = new Area<>(Set.of(riverZone1, riverZone2, lakeZone1, lakeZone2), List.of(), 0);


        assertEquals(0, Area.lakeCount(riverSystemAreaWithoutLake));

        assertEquals(2, Area.lakeCount(riverSystemAreaWithLake));
    }

    @Test
    void isClosed() {
        Area<Zone> openArea = new Area<>(new HashSet<>(), new ArrayList<>(), 2);

        Area<Zone> closedArea = new Area<>(new HashSet<>(), new ArrayList<>(), 0);

        assertFalse(openArea.isClosed());
        assertTrue(closedArea.isClosed());
    }

    @Test
    void isOccupied() {
        Area<Zone> emptyArea = new Area<>(new HashSet<>(), new ArrayList<>(), 0);

        List<PlayerColor> occupants = Arrays.asList(PlayerColor.RED, PlayerColor.BLUE);
        Area<Zone> occupiedArea = new Area<>(new HashSet<>(), occupants, 2);

        assertFalse(emptyArea.isOccupied());

        assertTrue(occupiedArea.isOccupied());
    }

    @Test
    void majorityOccupants() {
        Zone.Forest forestZone = new Zone.Forest(115, null);
        Area<Zone> area = new Area<>(Set.of(forestZone), List.of(PlayerColor.RED, PlayerColor.BLUE, PlayerColor.RED, GREEN, GREEN),2);
        Area<Zone> area2 = new Area<>(Set.of(forestZone), List.of(),2);

        Set<PlayerColor> majority = area.majorityOccupants();
        assertEquals(Set.of(PlayerColor.RED, GREEN), majority);
        assertEquals(Set.of(), area2.majorityOccupants());

    }

    @Test
    void connectTo() {
        Zone.Meadow zone1 = new Zone.Meadow(111,List.of(),null);
        Set<Zone> zones1 = new HashSet<>(List.of(zone1));
        List<PlayerColor> occupants1 = List.of(PlayerColor.RED);

        Area<Zone> area1 = new Area<>(zones1, occupants1, 1);

        Zone zone3 = new Zone.Meadow(112,List.of(),null);
        Zone zone4 = new Zone.Meadow(113,List.of(),null);
        Set<Zone> zones2 = new HashSet<>(Arrays.asList(zone3, zone4));


        List<PlayerColor> occupants2 = List.of(PlayerColor.BLUE);


        Area<Zone> area2 = new Area<>(zones2, occupants2, 1);


        Area<Zone> connectedArea = area1.connectTo(area2);

        assertTrue(connectedArea.zones().contains(zone1));
        assertTrue(connectedArea.zones().contains(zone3));
        assertTrue(connectedArea.zones().contains(zone4));


        assertTrue(connectedArea.occupants().contains(PlayerColor.RED));
        assertTrue(connectedArea.occupants().contains(PlayerColor.BLUE));

        assertEquals(connectedArea.openConnections(), 0);
    }

    @Test
    void withInitialOccupant() {
        Zone zone1 = new Zone.Meadow(111,List.of(),null);
        Zone zone2 = new Zone.Meadow(112,List.of(),null);
        Set<Zone> zones = new HashSet<>(Arrays.asList(zone1, zone2));

        List<PlayerColor> emptyOccupants = new ArrayList<>();

        Area<Zone> initialArea = new Area<>(zones, emptyOccupants, 2);

        Area<Zone> areaWithOccupant = initialArea.withInitialOccupant(PlayerColor.RED);

        assertEquals(areaWithOccupant.occupants().size(), 1);
        assertTrue(areaWithOccupant.occupants().contains(PlayerColor.RED));
    }

    @Test
    void withoutOccupant() {
        Zone.Meadow zone = new Zone.Meadow(111,List.of(),null);

        List<PlayerColor> initialOccupants = List.of(PlayerColor.RED, GREEN, PlayerColor.BLUE);

        Area<Zone> areaWithOccupants = new Area<>(Set.of(zone), initialOccupants, 3);

        PlayerColor occupantToRemove = GREEN;

        Area<Zone> areaWithoutOccupant = areaWithOccupants.withoutOccupant(occupantToRemove);

        assertFalse(areaWithoutOccupant.occupants().contains(occupantToRemove));
    }

    @Test
    void withoutOccupants() {
        Zone.Meadow zone1 = new Zone.Meadow(111,List.of(),null);
        Zone.Meadow zone2 = new Zone.Meadow(112,List.of(),null);
        Set<Zone> zones = new HashSet<>(Arrays.asList(zone1, zone2));

        List<PlayerColor> occupants = new ArrayList<>(Arrays.asList(PlayerColor.RED, PlayerColor.BLUE));

        Area<Zone> initialArea = new Area<>(zones, occupants, 2);

        Area<Zone> areaWithoutOccupants = initialArea.withoutOccupants();

        assertTrue(areaWithoutOccupants.occupants().isEmpty());
    }

    @Test
    void tileIds() {
        Zone.Water zone1 = new Zone.River(111,5,null);
        Zone.Water zone2 = new Zone.River(112,3, null);
        Zone.Water zone3 = new Zone.Lake(114, 10,null);

        // Create an area with the zones
        Area<Zone> area = new Area<>(Set.of(zone1, zone2, zone3), List.of(), 0);

        // Invoke the tileIds() method
        Set<Integer> result = area.tileIds();

        // Create a set of expected tile IDs
        Set<Integer> expectedTileIds = new HashSet<>();
        expectedTileIds.add(zone1.tileId());
        expectedTileIds.add(zone2.tileId());
        expectedTileIds.add(zone3.tileId());

        // Assert the result contains the expected tile IDs
        assertEquals(expectedTileIds, result);
    }

    @Test
    void zoneWithSpecialPower() {
        Zone.Meadow zoneWithPower = new Zone.Meadow(111,List.of(),Zone.SpecialPower.WILD_FIRE);

        Area<Zone> areaWithPower = new Area<>(Set.of(zoneWithPower), Collections.emptyList(), 0);

        Zone.SpecialPower targetPower = Zone.SpecialPower.WILD_FIRE;
        assertEquals(zoneWithPower, areaWithPower.zoneWithSpecialPower(targetPower));

        Zone.SpecialPower nonExistingPower = Zone.SpecialPower.SHAMAN;
        assertNull(areaWithPower.zoneWithSpecialPower(nonExistingPower));

    }
}