package ch.epfl.chacun;

import java.util.*;


/**
 * MessageBoard record class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */
public record MessageBoard(TextMaker textMaker, List<Message> messages) {
    /**
     * Constructor of message board
     * Makes the class immutable by copying the list
     *
     * @param textMaker to make the text for the messages
     * @param messages  displayed on the message board, from oldest to most recent
     */
    public MessageBoard {
        messages = List.copyOf(messages);
    }

    /**
     * Creates a new message board by adding a message to it
     *
     * @param newMessage to add
     * @return new message board
     */
    private MessageBoard createNewMessageBoard(Message newMessage) {
        List<Message> newList = new ArrayList<>(messages());
        newList.add(newMessage);
        return new MessageBoard(textMaker(), newList);
    }

    /**
     * Counts the number of animals of each kind that are in the meadow
     *
     * @param meadow           under consideration
     * @param cancelledAnimals animals that are cancelled, not counted
     * @return Map containing the number of animals of each kind that are in the meadow
     */
    private Map<Animal.Kind, Integer> countAnimals(Area<Zone.Meadow> meadow, Set<Animal> cancelledAnimals) {
        Map<Animal.Kind, Integer> animalCount = new HashMap<>();
        for (Animal animal : Area.animals(meadow, cancelledAnimals)) {
            Animal.Kind kind = animal.kind();
            animalCount.put(kind, animalCount.getOrDefault(kind, 0) + 1);
        }
        return animalCount;
    }

    /**
     * @return
     */
    public Map<PlayerColor, Integer> points() {
        Map<PlayerColor, Integer> table = new HashMap<>();
        for (Message m : messages()) {
            for (PlayerColor scorer : m.scorers()) {
                table.put(scorer, table.getOrDefault(scorer, 0) + m.points());
            }
        }
        return table;
    }

    public MessageBoard withScoredForest(Area<Zone.Forest> forest) {
        if (forest.isOccupied()) {
            Set<PlayerColor> scorers = forest.majorityOccupants();
            int mushroomGroupCount = forest.mushroomGroupCount(forest);
            int tileCount = forest.tileIds().size();
            int points = Points.forClosedForest(tileCount, mushroomGroupCount);
            Message message = new Message(textMaker().playersScoredForest(scorers, points, mushroomGroupCount, tileCount),
                    points, scorers, forest.tileIds());
            return createNewMessageBoard(message);
        }
        return this;
    }

    public MessageBoard withClosedForestWithMenhir(PlayerColor player, Area<Zone.Forest> forest) {
        Message message = new Message(textMaker().playerClosedForestWithMenhir(player), 0, Set.of(), forest.tileIds());
        return createNewMessageBoard(message);
    }

    public MessageBoard withScoredRiver(Area<Zone.River> river) {
        if (river.isOccupied()) {
            Set<PlayerColor> scorers = river.majorityOccupants();
            int fishCount = river.riverFishCount(river);
            int tileCount = river.tileIds().size();
            int points = Points.forClosedRiver(tileCount, fishCount);
            Message message = new Message(textMaker().playersScoredRiver(scorers, points, fishCount, tileCount),
                    points, scorers, river.tileIds());
            return createNewMessageBoard(message);
        }
        return this;
    }

    public MessageBoard withScoredHuntingTrap(PlayerColor scorer, Area<Zone.Meadow> adjacentMeadow) {
        Map<Animal.Kind, Integer> animalCount = countAnimals(adjacentMeadow, Set.of());
        int points = Points.forMeadow(animalCount.getOrDefault(Animal.Kind.MAMMOTH,0),
                animalCount.getOrDefault(Animal.Kind.AUROCHS,0),
                animalCount.getOrDefault(Animal.Kind.DEER,0));
        if (points > 0) {
            Message message = new Message(textMaker().playerScoredHuntingTrap(scorer, points, animalCount),
                    points, Set.of(scorer), adjacentMeadow.tileIds());
            return createNewMessageBoard(message);
        }
        return this;
    }

    public MessageBoard withScoredLogboat(PlayerColor scorer, Area<Zone.Water> riverSystem) {
        int lakeCount = riverSystem.lakeCount(riverSystem);
        int points = Points.forLogboat(lakeCount);
        Message message = new Message(textMaker().playerScoredLogboat(scorer, points, lakeCount),
                points, Set.of(scorer), riverSystem.tileIds());
        return createNewMessageBoard(message);
    }

    public MessageBoard withScoredMeadow(Area<Zone.Meadow> meadow, Set<Animal> cancelledAnimals) {
        if (meadow.isOccupied()) {
            Map<Animal.Kind, Integer> animalCount = countAnimals(meadow, cancelledAnimals);
            int points = Points.forMeadow(animalCount.getOrDefault(Animal.Kind.MAMMOTH, 0),
                    animalCount.getOrDefault(Animal.Kind.AUROCHS, 0),
                    animalCount.getOrDefault(Animal.Kind.DEER, 0));
            if (points > 0) {
                Set<PlayerColor> scorers = meadow.majorityOccupants();
                Message message = new Message(textMaker().playersScoredMeadow(scorers, points, animalCount),
                        points, scorers, meadow.tileIds());
                return createNewMessageBoard(message);
            }
        }
        return this;
    }

    public MessageBoard withScoredRiverSystem(Area<Zone.Water> riverSystem) {
        if (riverSystem.isOccupied()) {
            int fishCount = Area.riverSystemFishCount(riverSystem);
            int points = Points.forRiverSystem(fishCount);
            if (points > 0) {
                Set<PlayerColor> scorers = riverSystem.majorityOccupants();
                Message message = new Message(textMaker().playersScoredRiverSystem(scorers, points, fishCount),
                        points, scorers, riverSystem.tileIds());
                return createNewMessageBoard(message);
            }
        }
        return this;
    }

    public MessageBoard withScoredPitTrap(Area<Zone.Meadow> adjacentMeadow, Set<Animal> cancelledAnimals) {
        if (adjacentMeadow.isOccupied()) {
            Map<Animal.Kind, Integer> animalCount = countAnimals(adjacentMeadow, cancelledAnimals);
            int points = Points.forMeadow(animalCount.getOrDefault(Animal.Kind.MAMMOTH,0),
                    animalCount.getOrDefault(Animal.Kind.AUROCHS,0),
                    animalCount.getOrDefault(Animal.Kind.DEER,0));
            if (points > 0) {
                Set<PlayerColor> scorers = adjacentMeadow.majorityOccupants();
                Message message = new Message(textMaker().playersScoredPitTrap(scorers, points, animalCount),
                        points, scorers, adjacentMeadow.tileIds());
                return createNewMessageBoard(message);
            }
        }
        return this;
    }

    public MessageBoard withScoredRaft(Area<Zone.Water> riverSystem) {
        if (riverSystem.isOccupied()) {
            Set<PlayerColor> scorers = riverSystem.majorityOccupants();
            int points = Points.forRaft(riverSystem.lakeCount(riverSystem));
            Message message = new Message(textMaker().playersScoredRaft(scorers, points, riverSystem.lakeCount(riverSystem)),
                    points, scorers, riverSystem.tileIds());
            return createNewMessageBoard(message);
        }
        return this;
    }

    public MessageBoard withWinners(Set<PlayerColor> winners, int points) {
        Message message = new Message(textMaker().playersWon(winners, points),
                0, Set.of(), Set.of());
        return createNewMessageBoard(message);
    }

    /**
     * Message record class
     * Message to display on the message board
     */
    public record Message(String text, int points, Set<PlayerColor> scorers, Set<Integer> tileIds) {
        /**
         * Constructor of Message
         * Checks that text is not null and that points is not negative
         * Makes Message immutable by copying the sets
         *
         * @param text    constituting the message
         * @param points  associated to the message
         * @param scorers set of players who have won points
         * @param tileIds IDs of the associated tiles
         */
        public Message {
            Objects.requireNonNull(text);
            Preconditions.checkArgument(points >= 0);
            scorers = Set.copyOf(scorers);
            tileIds = Set.copyOf(tileIds);
        }
    }
}
