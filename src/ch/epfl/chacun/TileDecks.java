package ch.epfl.chacun;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Tile Decks record class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */
public record TileDecks(List<Tile> startTiles, List<Tile> normalTiles, List<Tile> menhirTiles) {
    /**
     * Makes the class immutable by copying the lists
     *
     * @param startTiles  copied list, contains the starting tile
     * @param normalTiles copied list, contains remaining normal tiles
     * @param menhirTiles copied list, contains remaining menhir tiles
     */
    public TileDecks {
        startTiles = List.copyOf(startTiles);
        normalTiles = List.copyOf(normalTiles);
        menhirTiles = List.copyOf(menhirTiles);
    }

    private List<Tile> deck(Tile.Kind kind) {
        switch (kind) {
            case START -> {
                return startTiles;
            }
            case NORMAL -> {
                return normalTiles;
            }
            case MENHIR -> {
                return menhirTiles;
            }
        }
        return null;
    }

    /**
     * Gives the number of tiles in the deck of the corresponding kind
     *
     * @param kind kind of the tiles
     * @return number of tiles in the deck
     */
    public int deckSize(Tile.Kind kind) {
        return deck(kind).size();
    }

    /**
     * Gives the top tile of the deck of the corresponding kind
     *
     * @param kind of th tiles
     * @return top tile of the deck, can be null
     */
    public Tile topTile(Tile.Kind kind) {
        if (deck(kind).isEmpty()) {
            return null;
        }
        return deck(kind).get(0);
    }

    /**
     * Gives a new set of 3 decks with the top tile of the deck of the given kind drawn
     *
     * @param kind of the tiles
     * @return new set of decks
     * @throws IllegalArgumentException if the deck is empty
     */
    public TileDecks withTopTileDrawn(Tile.Kind kind) {
        List<Tile> newDeck = new ArrayList<>(deck(kind).subList(1, deckSize(kind)));

        Preconditions.checkArgument(!deck(kind).isEmpty());

        switch (kind) {
            case START -> {
                return new TileDecks(newDeck, this.normalTiles, this.menhirTiles);
            }
            case NORMAL -> {
                return new TileDecks(this.startTiles, newDeck, this.menhirTiles);
            }
            case MENHIR -> {
                return new TileDecks(this.startTiles, this.normalTiles, newDeck);
            }
        }
        return this;
    }

    /**
     * Removes from the deck of the given kind all tiles that do not satisfy the given condition
     *
     * @param kind      of the tiles
     * @param predicate condition
     * @return new deck containing only valid tiles
     */
    public TileDecks withTopTileDrawnUntil(Tile.Kind kind, Predicate<Tile> predicate) {
        if (topTile(kind) != null && !predicate.test(topTile(kind))) {
            return withTopTileDrawn(kind).withTopTileDrawnUntil(kind, predicate);
        }
        return this;
    }
}