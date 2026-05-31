package ch.epfl.chacun.myTests;

import ch.epfl.chacun.*;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class MyMessageBoardTest {

    class Message implements TextMaker {

        @Override
        public String playerName(PlayerColor playerColor) {
            return new StringJoiner(" ")
                    .add(String.valueOf(playerColor))
                    .toString();
        }

        @Override
        public String points(int points) {
            return new StringJoiner(" ")
                    .add(String.valueOf(points))
                    .toString();
        }

        @Override
        public String playerClosedForestWithMenhir(PlayerColor player) {
            return new StringJoiner(" ")
                    .add(String.valueOf(player))
                    .toString();
        }

        @Override
        public String playersScoredForest(Set<PlayerColor> scorers, int points, int mushroomGroupCount, int tileCount) {
            return new StringJoiner(" ")
                    .add((new TreeSet<>(scorers)).toString())
                    .add(String.valueOf(points))
                    .add(String.valueOf(mushroomGroupCount))
                    .add(String.valueOf(tileCount))
                    .toString();
        }

        @Override
        public String playersScoredRiver(Set<PlayerColor> scorers, int points, int fishCount, int tileCount) {
            return new StringJoiner(" ")
                    .add(scorers.toString())
                    .add(String.valueOf(points))
                    .add(String.valueOf(fishCount))
                    .add(String.valueOf(tileCount))
                    .toString();
        }

        @Override
        public String playerScoredHuntingTrap(PlayerColor scorer, int points, Map<Animal.Kind, Integer> animals) {
            return new StringJoiner(" ")
                    .add(String.valueOf(scorer))
                    .add(String.valueOf(points))
                    .add((new TreeMap<>(animals).toString()))
                    .toString();
        }

        @Override
        public String playerScoredLogboat(PlayerColor scorer, int points, int lakeCount) {
            return new StringJoiner(" ")
                    .add(String.valueOf(scorer))
                    .add(String.valueOf(points))
                    .add(String.valueOf(lakeCount))
                    .toString();
        }

        @Override
        public String playersScoredMeadow(Set<PlayerColor> scorers, int points, Map<Animal.Kind, Integer> animals) {
            return new StringJoiner(" ")
                    .add(scorers.toString())
                    .add(String.valueOf(points))
                    .add((new TreeMap<>(animals).toString()))
                    .toString();
        }

        @Override
        public String playersScoredRiverSystem(Set<PlayerColor> scorers, int points, int fishCount) {
            return new StringJoiner(" ")
                    .add(scorers.toString())
                    .add(String.valueOf(points))
                    .add(String.valueOf(fishCount))
                    .toString();
        }

        @Override
        public String playersScoredPitTrap(Set<PlayerColor> scorers, int points, Map<Animal.Kind, Integer> animals) {
            return new StringJoiner(" ")
                    .add(scorers.toString())
                    .add(String.valueOf(points))
                    .add((new TreeMap<>(animals).toString()))
                    .toString();
        }

        @Override
        public String playersScoredRaft(Set<PlayerColor> scorers, int points, int lakeCount) {
            return new StringJoiner(" ")
                    .add(scorers.toString())
                    .add(String.valueOf(points))
                    .add(String.valueOf(lakeCount))
                    .toString();
        }

        @Override
        public String playersWon(Set<PlayerColor> winners, int points) {
            return new StringJoiner(" ")
                    .add(winners.toString())
                    .add(String.valueOf(points))
                    .toString();
        }

        @Override
        public String clickToOccupy() {
            return null;
        }

        @Override
        public String clickToUnoccupy() {
            return null;
        }
    }

    Message message = new Message();

    @Test
    void points() {
        MessageBoard.Message message1 = new MessageBoard.Message(message.playersScoredMeadow(Set.of(PlayerColor.RED), 10, new HashMap<>()),
                10, Set.of(PlayerColor.RED), Set.of(1, 2));
        MessageBoard.Message message2 = new MessageBoard.Message(message.playersScoredForest(Set.of(PlayerColor.BLUE, PlayerColor.GREEN),
                5, 3, 4), 5, Set.of(PlayerColor.BLUE, PlayerColor.GREEN), Set.of(3, 4));

        MessageBoard messageBoard = new MessageBoard(message, List.of(message1, message2));

        Map<PlayerColor, Integer> expectedPoints = new HashMap<>();
        expectedPoints.put(PlayerColor.RED, 10);
        expectedPoints.put(PlayerColor.BLUE, 5);
        expectedPoints.put(PlayerColor.GREEN, 5);

        Map<PlayerColor, Integer> actualPoints = messageBoard.points();

        assertEquals(expectedPoints, actualPoints);
    }

    @Test
    void withScoredForest() {
        MessageBoard messageBoard = new MessageBoard(message, List.of());

        Zone.Forest zone1 = new Zone.Forest(111, null);
        Zone.Forest zone2 = new Zone.Forest(122, null);

        Set<Integer> tileIds = Set.of(zone1.tileId(), zone2.tileId());

        Area<Zone.Forest> emptyForest = new Area<>(Set.of(zone1, zone2), List.of(), 0);

        MessageBoard updatedMessageBoard = messageBoard.withScoredForest(emptyForest);

        assertEquals(messageBoard, updatedMessageBoard);

        List<PlayerColor> scorers = List.of(PlayerColor.BLUE, PlayerColor.RED);

        Area<Zone.Forest> occupiedForest = new Area<>(Set.of(zone1, zone2), scorers, 0);

        updatedMessageBoard = messageBoard.withScoredForest(occupiedForest);

        assertEquals(1, updatedMessageBoard.messages().size());
        MessageBoard.Message expectedMessage = new MessageBoard.Message(
                message.playersScoredForest(Set.of(PlayerColor.BLUE, PlayerColor.RED),
                        Points.forClosedForest(tileIds.size(), 0), 0, tileIds.size()),
                Points.forClosedForest(tileIds.size(), 0), Set.of(PlayerColor.RED, PlayerColor.BLUE), tileIds);
        assertEquals(expectedMessage, updatedMessageBoard.messages().get(0));
    }

    @Test
    void withClosedForestWithMenhir() {
        List<MessageBoard.Message> messages = new ArrayList<>();

        MessageBoard messageBoard = new MessageBoard(message, messages);

        PlayerColor player = PlayerColor.RED;

        Zone.Forest zone = new Zone.Forest(1, null);
        Area<Zone.Forest> forest = new Area<>(Set.of(zone), List.of(), 0);

        MessageBoard updatedMessageBoard = messageBoard.withClosedForestWithMenhir(player, forest);

        MessageBoard.Message expectedMessage = new MessageBoard.Message(message.playerClosedForestWithMenhir(player), 0, Set.of(), forest.tileIds());

        assertEquals(1, updatedMessageBoard.messages().size());
        assertEquals(expectedMessage, updatedMessageBoard.messages().get(0));
    }

    @Test
    void withScoredRiver() {
        List<MessageBoard.Message> messages = new ArrayList<>();
        MessageBoard messageBoard = new MessageBoard(message, messages);

        Zone.River zone = new Zone.River(1, 0, null);
        Area<Zone.River> river = new Area<>(Set.of(zone), List.of(), 0);

        MessageBoard updatedMessageBoard = messageBoard.withScoredRiver(river);

        MessageBoard.Message expectedMessage = null;

        if (river.isOccupied()) {
            Set<PlayerColor> scorers = river.majorityOccupants();
            int fishCount = river.riverFishCount(river);
            int tileCount = river.tileIds().size();
            int points = Points.forClosedRiver(tileCount, fishCount);
            expectedMessage = new MessageBoard.Message(
                    message.playersScoredRiver(scorers, points, fishCount, tileCount),
                    points, scorers, river.tileIds());
        }
        if (expectedMessage != null) {
            assertEquals(1, updatedMessageBoard.messages().size());
            assertEquals(expectedMessage, updatedMessageBoard.messages().get(0));
        } else {
            assertEquals(0, updatedMessageBoard.messages().size());
        }
    }

    @Test
    void withScoredHuntingTrap() {
        List<MessageBoard.Message> messages = new ArrayList<>();

        MessageBoard messageBoard = new MessageBoard(message, messages);

        PlayerColor scorer = PlayerColor.RED;

        Animal animal = new Animal(1110, Animal.Kind.DEER);
        Animal animal2 = new Animal(1111, Animal.Kind.MAMMOTH);
        Animal animal3 = new Animal(1140, Animal.Kind.AUROCHS);

        ArrayList<Animal> animals = new ArrayList<>(Arrays.asList(animal, animal2, animal3));
        Zone.Meadow zone = new Zone.Meadow(1, animals, null);

        Area<Zone.Meadow> meadow = new Area<>(Set.of(zone), List.of(), 0);

        MessageBoard updatedMessageBoard = messageBoard.withScoredHuntingTrap(scorer, meadow);

        assertEquals(1, updatedMessageBoard.messages().size());

        MessageBoard.Message addedMessage = updatedMessageBoard.messages().get(0);

        int points = Points.forMeadow(1, 1, 1);

        MessageBoard.Message expectedMessage = new MessageBoard.Message(
                message.playerScoredHuntingTrap(scorer, points, Map.of(
                        Animal.Kind.DEER, 1,
                        Animal.Kind.MAMMOTH, 1,
                        Animal.Kind.AUROCHS, 1
                )),
                points, Set.of(scorer), meadow.tileIds());

        assertEquals(expectedMessage, addedMessage);
    }

    @Test
    void withScoredLogboat() {
        List<MessageBoard.Message> messages = new ArrayList<>();

        MessageBoard messageBoard = new MessageBoard(message, messages);

        PlayerColor scorer = PlayerColor.RED;

        Zone.Lake lake1 = new Zone.Lake(1, 10, null);
        Zone.Lake lake2 = new Zone.Lake(2, 8, null);
        Area<Zone.Water> riverSystem = new Area<>(Set.of(lake1, lake2), List.of(), 0);

        MessageBoard updatedMessageBoard = messageBoard.withScoredLogboat(scorer, riverSystem);

        assertEquals(1, updatedMessageBoard.messages().size());

        MessageBoard.Message addedMessage = updatedMessageBoard.messages().get(0);

        int points = Points.forLogboat(2);

        MessageBoard.Message expectedMessage = new MessageBoard.Message(
                message.playerScoredLogboat(scorer, points, 2),
                points, Set.of(scorer), riverSystem.tileIds());

        assertEquals(expectedMessage, addedMessage);
    }

    @Test
    void withScoredMeadow() {
        List<MessageBoard.Message> messages = new ArrayList<>();

        MessageBoard messageBoard = new MessageBoard(message, messages);

        PlayerColor scorer = PlayerColor.RED;

        Animal animal = new Animal(1110, Animal.Kind.MAMMOTH);
        Animal animal2 = new Animal(1111, Animal.Kind.AUROCHS);
        Animal animal3 = new Animal(1140, Animal.Kind.DEER);

        ArrayList<Animal> animals = new ArrayList<>(Arrays.asList(animal, animal2, animal3));
        Zone.Meadow zone = new Zone.Meadow(1, animals, null);
        Zone.Meadow zone1 = new Zone.Meadow(2, animals, null);

        Area<Zone.Meadow> meadow = new Area<>(Set.of(zone, zone1), List.of(scorer), 0);

        Set<Animal> cancelledAnimals = new HashSet<>();

        MessageBoard updatedMessageBoard = messageBoard.withScoredMeadow(meadow, cancelledAnimals);

        MessageBoard.Message addedMessage = updatedMessageBoard.messages().getFirst();

        int points = Points.forMeadow(1, 1, 1);

        MessageBoard.Message expectedMessage = new MessageBoard.Message(
                message.playersScoredMeadow(Set.of(scorer), points, Map.of(
                        Animal.Kind.MAMMOTH, 1,
                        Animal.Kind.AUROCHS, 1,
                        Animal.Kind.DEER, 1
                )),
                points, Set.of(scorer), meadow.tileIds());

        assertEquals(1, updatedMessageBoard.messages().size());
        assertEquals(expectedMessage.text(), addedMessage.text());
        assertEquals(expectedMessage.points(), addedMessage.points());
    }

    @Test
    void withScoredRiverSystem() {
        List<MessageBoard.Message> messages = new ArrayList<>();

        MessageBoard messageBoard = new MessageBoard(message, messages);

        PlayerColor scorer = PlayerColor.RED;

        Zone.Lake lake1 = new Zone.Lake(1, 10, null);
        Zone.Lake lake2 = new Zone.Lake(2, 8, null);
        Area<Zone.Water> riverSystem = new Area<>(Set.of(lake1, lake2), List.of(), 0);

        MessageBoard updatedMessageBoard = messageBoard.withScoredRiverSystem(riverSystem);

        assertEquals(0, updatedMessageBoard.messages().size());

        int fishCount = 18;

        riverSystem = new Area<>(Set.of(lake1, lake2), List.of(scorer), fishCount);

        updatedMessageBoard = messageBoard.withScoredRiverSystem(riverSystem);

        MessageBoard.Message addedMessage = updatedMessageBoard.messages().get(0);

        int points = Points.forRiverSystem(fishCount);

        MessageBoard.Message expectedMessage = new MessageBoard.Message(
                message.playersScoredRiverSystem(Set.of(scorer), points, fishCount),
                points, Set.of(scorer), riverSystem.tileIds());
        assertEquals(1, updatedMessageBoard.messages().size());
        assertEquals(expectedMessage, addedMessage);
    }

    @Test
    void withScoredPitTrap() {
        MessageBoard messageBoard = new MessageBoard(message, new ArrayList<>());

        PlayerColor scorer = PlayerColor.RED;

        Animal animal1 = new Animal(1110, Animal.Kind.MAMMOTH);
        Animal animal2 = new Animal(1111, Animal.Kind.AUROCHS);
        Animal animal3 = new Animal(1140, Animal.Kind.DEER);

        Zone.Meadow zone = new Zone.Meadow(1, List.of(animal1, animal2, animal3), null);

        Area<Zone.Meadow> meadow = new Area<>(Set.of(zone), List.of(), 0);

        Set<Animal> cancelledAnimals = Set.of();

        MessageBoard updatedMessageBoard = messageBoard.withScoredPitTrap(meadow, cancelledAnimals);

        assertEquals(0, updatedMessageBoard.messages().size());

        meadow = new Area<>(Set.of(zone), List.of(scorer), 1);

        updatedMessageBoard = messageBoard.withScoredPitTrap(meadow, cancelledAnimals);

        assertEquals(1, updatedMessageBoard.messages().size());

        MessageBoard.Message addedMessage = updatedMessageBoard.messages().get(0);

        int expectedPoints = Points.forMeadow(1, 1, 1);

        Map<Animal.Kind, Integer> expectedAnimalCounts = new LinkedHashMap<>();
        expectedAnimalCounts.put(Animal.Kind.DEER, 1);
        expectedAnimalCounts.put(Animal.Kind.MAMMOTH, 1);
        expectedAnimalCounts.put(Animal.Kind.AUROCHS, 1);

        MessageBoard.Message expectedMessage = new MessageBoard.Message(
                message.playersScoredPitTrap(Set.of(scorer), expectedPoints, expectedAnimalCounts),
                expectedPoints, Set.of(scorer), meadow.tileIds());

        assertEquals(expectedMessage, addedMessage);
    }

    @Test
    void withScoredRaft() {
        List<MessageBoard.Message> messages = new ArrayList<>();

        MessageBoard messageBoard = new MessageBoard(message, messages);

        PlayerColor scorer = PlayerColor.RED;

        Zone.Lake lake1 = new Zone.Lake(1, 10, null);
        Zone.Lake lake2 = new Zone.Lake(2, 8, null);
        Area<Zone.Water> riverSystem = new Area<>(Set.of(lake1, lake2), List.of(), 0);

        MessageBoard updatedMessageBoard = messageBoard.withScoredRaft(riverSystem);

        assertEquals(0, updatedMessageBoard.messages().size());

        riverSystem = new Area<>(Set.of(lake1, lake2), List.of(scorer), 1);

        updatedMessageBoard = messageBoard.withScoredRaft(riverSystem);

        assertEquals(1, updatedMessageBoard.messages().size());

        MessageBoard.Message addedMessage = updatedMessageBoard.messages().get(0);

        int points = Points.forRaft(riverSystem.lakeCount(riverSystem));

        MessageBoard.Message expectedMessage = new MessageBoard.Message(
                message.playersScoredRaft(Set.of(scorer), points, riverSystem.lakeCount(riverSystem)),
                points, Set.of(scorer), riverSystem.tileIds());

        assertEquals(expectedMessage, addedMessage);
    }

    @Test
    void withWinners() {
        List<MessageBoard.Message> messages = new ArrayList<>();

        MessageBoard messageBoard = new MessageBoard(message, messages);

        Set<PlayerColor> winners = Set.of(PlayerColor.RED, PlayerColor.BLUE);
        int points = 100;

        MessageBoard updatedMessageBoard = messageBoard.withWinners(winners, points);

        assertEquals(1, updatedMessageBoard.messages().size());

        MessageBoard.Message addedMessage = updatedMessageBoard.messages().get(0);

        MessageBoard.Message expectedMessage = new MessageBoard.Message(
                message.playersWon(winners, points), 0, Set.of(), Set.of());

        assertEquals(expectedMessage, addedMessage);
    }
}
