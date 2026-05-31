package ch.epfl.chacun;

/**
 * Preconditions class
 *
 * @author Neha Chakraborty (373384)
 * @author Noémie Egger (374965)
 */
public final class Preconditions {
    private Preconditions() {}

    /**
     *
     * @param shouldBeTrue condition that has to be true
     * @throws  IllegalArgumentException if argument is false
     */
    public static void checkArgument(boolean shouldBeTrue) {
        if (!shouldBeTrue) {
            throw new IllegalArgumentException();
        }
    }
}
