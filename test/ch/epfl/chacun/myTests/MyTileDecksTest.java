package ch.epfl.chacun.myTests;

import ch.epfl.chacun.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;

class MyTileDecksTest {

    @Test
    void deckSizeWorks() {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal(0, Animal.Kind.MAMMOTH));
        animals.add(new Animal(1, Animal.Kind.AUROCHS));

        Zone.Meadow myMeadow1 = new Zone.Meadow(560, animals, null);
        Zone.Forest myForest1 = new Zone.Forest(561, Zone.Forest.Kind.PLAIN);
        Zone.River myRiver1 = new Zone.River(563, 1, new Zone.Lake(568, 0, null));
        Zone.Meadow mySndMeadow1 = new Zone.Meadow(562, new ArrayList<>(), null);

        Tile tile1 = new Tile(56, Tile.Kind.START, new TileSide.Meadow(myMeadow1), new TileSide.Forest(myForest1),
                new TileSide.Forest(myForest1), new TileSide.River(myMeadow1, myRiver1, mySndMeadow1));
        Tile tile2 = new Tile(56, Tile.Kind.MENHIR, new TileSide.Forest(myForest1), new TileSide.Forest(myForest1),
                new TileSide.Meadow(myMeadow1), new TileSide.River(myMeadow1, myRiver1, mySndMeadow1));
        Tile tile3 = new Tile(56, Tile.Kind.MENHIR, new TileSide.River(myMeadow1, myRiver1, mySndMeadow1), new TileSide.Forest(myForest1),
                new TileSide.Forest(myForest1), new TileSide.River(myMeadow1, myRiver1, mySndMeadow1));
        Tile tile4 = new Tile(56, Tile.Kind.MENHIR, new TileSide.Meadow(myMeadow1), new TileSide.Forest(myForest1),
                new TileSide.Forest(myForest1), new TileSide.River(myMeadow1, myRiver1, mySndMeadow1));

        List<Tile> normalTiles = new ArrayList<>();
        List<Tile> menhirTiles = new ArrayList<>();
        menhirTiles.add(tile4);
        menhirTiles.add(tile2);
        menhirTiles.add(tile3);
        List<Tile> startTiles = new ArrayList<>();
        startTiles.add(tile1);

        TileDecks testDeck = new TileDecks(startTiles, normalTiles, menhirTiles);

        assertEquals(0, testDeck.deckSize(Tile.Kind.NORMAL));
        assertEquals(3, testDeck.deckSize(Tile.Kind.MENHIR));
        assertEquals(1, testDeck.deckSize(Tile.Kind.START));
    }

    @Test
    void topTileWorks() {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal(0, Animal.Kind.MAMMOTH));
        animals.add(new Animal(1, Animal.Kind.AUROCHS));

        Zone.Meadow myMeadow1 = new Zone.Meadow(560, animals, null);
        Zone.Forest myForest1 = new Zone.Forest(561, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver1 = new Zone.River(563, 1, new Zone.Lake(568, 1, Zone.SpecialPower.LOGBOAT));
        Zone.Meadow mySndMeadow1 = new Zone.Meadow(562, new ArrayList<>(), null);

        Zone.Meadow myMeadow2 = new Zone.Meadow(570, animals, Zone.SpecialPower.SHAMAN);
        Zone.Forest myForest2 = new Zone.Forest(571, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver2 = new Zone.River(573, 2, new Zone.Lake(578, 0, Zone.SpecialPower.LOGBOAT));
        Zone.Meadow mySndMeadow2 = new Zone.Meadow(572, new ArrayList<>(), null);

        Zone.River myRiver3 = new Zone.River(583, 0, new Zone.Lake(588, 2, null));
        Zone.Meadow myMeadow3 = new Zone.Meadow(580, animals, Zone.SpecialPower.HUNTING_TRAP);
        Zone.Forest myForest3 = new Zone.Forest(581, Zone.Forest.Kind.WITH_MENHIR);
        Zone.Meadow mySndMeadow3 = new Zone.Meadow(582, new ArrayList<>(), null);

        Zone.Meadow myMeadow4 = new Zone.Meadow(590, animals, Zone.SpecialPower.WILD_FIRE);
        Zone.Forest myForest4 = new Zone.Forest(591, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver4 = new Zone.River(593, 0, null);
        Zone.Meadow mySndMeadow4 = new Zone.Meadow(592, new ArrayList<>(), null);

        Tile tile1 = new Tile(56, Tile.Kind.START, new TileSide.Meadow(myMeadow1), new TileSide.Forest(myForest1),
                new TileSide.Forest(myForest1), new TileSide.River(myMeadow1, myRiver1, mySndMeadow1));
        Tile tile2 = new Tile(57, Tile.Kind.MENHIR, new TileSide.Forest(myForest2), new TileSide.Forest(myForest2),
                new TileSide.Meadow(myMeadow1), new TileSide.River(myMeadow2, myRiver2, mySndMeadow2));
        Tile tile3 = new Tile(58, Tile.Kind.MENHIR, new TileSide.River(myMeadow3, myRiver3, mySndMeadow3), new TileSide.Forest(myForest3),
                new TileSide.Forest(myForest3), new TileSide.River(myMeadow3, myRiver3, mySndMeadow3));
        Tile tile4 = new Tile(59, Tile.Kind.MENHIR, new TileSide.Meadow(myMeadow4), new TileSide.Forest(myForest4),
                new TileSide.Forest(myForest4), new TileSide.River(myMeadow4, myRiver4, mySndMeadow4));

        List<Tile> normalTiles = new ArrayList<>();
        List<Tile> menhirTiles = new ArrayList<>();
        menhirTiles.add(tile4);
        menhirTiles.add(tile2);
        menhirTiles.add(tile3);
        List<Tile> startTiles = new ArrayList<>();
        startTiles.add(tile1);

        TileDecks testDeck = new TileDecks(startTiles, normalTiles, menhirTiles);

        assertEquals(tile4, testDeck.topTile(Tile.Kind.MENHIR));
        assertEquals(tile1, testDeck.topTile(Tile.Kind.START));
        assertNull(testDeck.topTile(Tile.Kind.NORMAL));
    }

    @Test
    void withTopTileDrawnWorks() {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal(0, Animal.Kind.MAMMOTH));
        animals.add(new Animal(1, Animal.Kind.AUROCHS));

        Zone.Meadow myMeadow1 = new Zone.Meadow(560, animals, null);
        Zone.Forest myForest1 = new Zone.Forest(561, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver1 = new Zone.River(563, 1, new Zone.Lake(568, 1, Zone.SpecialPower.LOGBOAT));
        Zone.Meadow mySndMeadow1 = new Zone.Meadow(562, new ArrayList<>(), null);

        Zone.Meadow myMeadow2 = new Zone.Meadow(570, animals, Zone.SpecialPower.SHAMAN);
        Zone.Forest myForest2 = new Zone.Forest(571, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver2 = new Zone.River(573, 2, new Zone.Lake(578, 0, Zone.SpecialPower.LOGBOAT));
        Zone.Meadow mySndMeadow2 = new Zone.Meadow(572, new ArrayList<>(), null);

        Zone.River myRiver3 = new Zone.River(583, 0, new Zone.Lake(588, 2, null));
        Zone.Meadow myMeadow3 = new Zone.Meadow(580, animals, Zone.SpecialPower.HUNTING_TRAP);
        Zone.Forest myForest3 = new Zone.Forest(581, Zone.Forest.Kind.WITH_MENHIR);
        Zone.Meadow mySndMeadow3 = new Zone.Meadow(582, new ArrayList<>(), null);

        Zone.Meadow myMeadow4 = new Zone.Meadow(590, animals, Zone.SpecialPower.WILD_FIRE);
        Zone.Forest myForest4 = new Zone.Forest(591, Zone.Forest.Kind.WITH_MENHIR);
        Zone.River myRiver4 = new Zone.River(593, 0, null);
        Zone.Meadow mySndMeadow4 = new Zone.Meadow(592, new ArrayList<>(), null);

        Tile tile1 = new Tile(56, Tile.Kind.START, new TileSide.Meadow(myMeadow1), new TileSide.Forest(myForest1),
                new TileSide.Forest(myForest1), new TileSide.River(myMeadow1, myRiver1, mySndMeadow1));
        Tile tile2 = new Tile(57, Tile.Kind.MENHIR, new TileSide.Forest(myForest2), new TileSide.Forest(myForest2),
                new TileSide.Meadow(myMeadow1), new TileSide.River(myMeadow2, myRiver2, mySndMeadow2));
        Tile tile3 = new Tile(58, Tile.Kind.MENHIR, new TileSide.River(myMeadow3, myRiver3, mySndMeadow3), new TileSide.Forest(myForest3),
                new TileSide.Forest(myForest3), new TileSide.River(myMeadow3, myRiver3, mySndMeadow3));
        Tile tile4 = new Tile(59, Tile.Kind.MENHIR, new TileSide.Meadow(myMeadow4), new TileSide.Forest(myForest4),
                new TileSide.Forest(myForest4), new TileSide.River(myMeadow4, myRiver4, mySndMeadow4));

        List<Tile> normalTiles = new ArrayList<>();
        List<Tile> menhirTiles = new ArrayList<>();
        menhirTiles.add(tile4);
        menhirTiles.add(tile2);
        menhirTiles.add(tile3);
        List<Tile> startTiles = new ArrayList<>();
        startTiles.add(tile1);

        TileDecks testDeck = new TileDecks(startTiles, normalTiles, menhirTiles);

        assertEquals(tile2, testDeck.withTopTileDrawn(Tile.Kind.MENHIR).topTile(Tile.Kind.MENHIR));
        assertNull(testDeck.withTopTileDrawn(Tile.Kind.START).topTile(Tile.Kind.START));
        assertThrows(IllegalArgumentException.class, () -> {
            testDeck.withTopTileDrawn(Tile.Kind.NORMAL);
        });
    }

    @Test
    void withTopTileDrawnUntilWorks() {
        final class TileHasManyZones implements Predicate<Tile> {
            @Override
            public boolean test(Tile tile) {
                return tile.zones().size() > 1;
            }
        }

        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal(0, Animal.Kind.MAMMOTH));
        animals.add(new Animal(1, Animal.Kind.AUROCHS));

        Zone.Forest myForest1 = new Zone.Forest(561, Zone.Forest.Kind.WITH_MENHIR);
        TileSide tileSide1 = new TileSide.Forest(myForest1);

        Zone.Meadow myMeadow2 = new Zone.Meadow(570, animals, Zone.SpecialPower.SHAMAN);
        TileSide tileSide2 = new TileSide.Meadow(myMeadow2);

        Zone.River myRiver3 = new Zone.River(583, 0, new Zone.Lake(588, 2, null));
        Zone.Meadow myMeadow3 = new Zone.Meadow(580, animals, Zone.SpecialPower.HUNTING_TRAP);
        Zone.Meadow mySndMeadow3 = new Zone.Meadow(582, new ArrayList<>(), null);
        TileSide tileSide3 = new TileSide.River(myMeadow3, myRiver3, mySndMeadow3);

        Zone.Meadow myMeadow5 = new Zone.Meadow(550, animals, null);
        Zone.Forest myForest5 = new Zone.Forest(551, Zone.Forest.Kind.PLAIN);
        Zone.River myRiver5 = new Zone.River(553, 0, null);
        Zone.Meadow mySndMeadow5 = new Zone.Meadow(552, new ArrayList<>(), null);

        Tile tile1 = new Tile(56, Tile.Kind.MENHIR, tileSide1, tileSide1, tileSide1, tileSide1);
        Tile tile2 = new Tile(57, Tile.Kind.MENHIR, tileSide2, tileSide2, tileSide2, tileSide2);
        Tile tile3 = new Tile(58, Tile.Kind.MENHIR, tileSide3, tileSide3, tileSide3, tileSide3);
        Tile tile4 = new Tile(59, Tile.Kind.NORMAL, tileSide1, tileSide1, tileSide1, tileSide1);
        Tile tile5 = new Tile(55, Tile.Kind.MENHIR, new TileSide.Meadow(myMeadow5), new TileSide.Forest(myForest5),
                new TileSide.Forest(myForest5), new TileSide.River(myMeadow5, myRiver5, mySndMeadow5));

        List<Tile> emptyDeck = new ArrayList<>();
        List<Tile> normalDeck = new ArrayList<>();
        normalDeck.add(tile1);
        normalDeck.add(tile2);
        normalDeck.add(tile5);
        normalDeck.add(tile3);
        List<Tile> becomesEmptyDeck = new ArrayList<>();
        becomesEmptyDeck.add(tile4);

        TileDecks testDeck = new TileDecks(emptyDeck, becomesEmptyDeck, normalDeck);

        assertEquals(0, testDeck.withTopTileDrawnUntil(Tile.Kind.START, new TileHasManyZones()).deckSize(Tile.Kind.START));
        assertEquals(tile5, testDeck.withTopTileDrawnUntil(Tile.Kind.MENHIR, new TileHasManyZones()).topTile(Tile.Kind.MENHIR));
        assertEquals(2, testDeck.withTopTileDrawnUntil(Tile.Kind.MENHIR, new TileHasManyZones()).deckSize(Tile.Kind.MENHIR));
        assertEquals(0, testDeck.withTopTileDrawnUntil(Tile.Kind.NORMAL, new TileHasManyZones()).deckSize(Tile.Kind.NORMAL));
    }
}