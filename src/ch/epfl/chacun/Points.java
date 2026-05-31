package ch.epfl.chacun;

/**
 * Points class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */
public final class Points {
    private Points() {
    }

    /**
     * Computes points obtained by the majority occupants when a forest is closed
     *
     * @param tileCount          number of tiles
     * @param mushroomGroupCount number of mushroom groups
     * @return number of points obtained
     */
    public static int forClosedForest(int tileCount, int mushroomGroupCount) {
        Preconditions.checkArgument(tileCount > 1);
        Preconditions.checkArgument(mushroomGroupCount >= 0);

        return (2 * tileCount + 3 * mushroomGroupCount);

    }

    /**
     * Computes points obtained by the majority occupants when a river is closed
     *
     * @param tileCount number of tiles
     * @param fishCount number of fish
     * @return number of points obtained
     */
    public static int forClosedRiver(int tileCount, int fishCount) {
        Preconditions.checkArgument(tileCount > 1);
        Preconditions.checkArgument(fishCount >= 0);

        return (tileCount + fishCount);

    }

    /**
     * Computes points obtained by the majority occupants of a meadow
     *
     * @param mammothCount number of mammoth
     * @param aurochsCount number of aurochs
     * @param deerCount    number of deer
     * @return number of points obtained
     */
    public static int forMeadow(int mammothCount, int aurochsCount, int deerCount) {
        Preconditions.checkArgument(mammothCount >= 0);
        Preconditions.checkArgument(aurochsCount >= 0);
        Preconditions.checkArgument(deerCount >= 0);

        return (3 * mammothCount + 2 * aurochsCount + deerCount);

    }

    /**
     * Computes points obtained by the majority occupants of a river system
     *
     * @param fishCount number of fish
     * @return number of points obtained
     */
    public static int forRiverSystem(int fishCount) {

        Preconditions.checkArgument(fishCount >= 0);

        return fishCount;

    }

    /**
     * Computes points obtained by a player who places a Logboat
     *
     * @param lakeCount number of lakes in the river system
     * @return number of points obtained
     */
    public static int forLogboat(int lakeCount) {
        Preconditions.checkArgument(lakeCount > 0);

        return lakeCount * 2;
    }

    /**
     * Computes additional points obtained by the majority occupants of a river System containing a raft
     *
     * @param lakeCount number of lakes in the river system
     * @return number of points obtained
     */
    public static int forRaft(int lakeCount) {
        Preconditions.checkArgument(lakeCount > 0);

        return lakeCount;
    }
}