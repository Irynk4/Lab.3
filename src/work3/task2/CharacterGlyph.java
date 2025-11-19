package work3.task2;

/**
 * The Concrete Flyweight.
 * Implements the interface and stores *intrinsic* (immutable) state.
 * In this case, the intrinsic state is the character itself.
 *
 */
public class CharacterGlyph implements Glyph {

    /**
     * Intrinsic State: the character code itself.
     * It is immutable and shared across many contexts.
     *
     */
    private final char character;

    /**
     * Constructor is package-private or public, but typically called by the Factory.
     * @param character The character to store.
     */
    public CharacterGlyph(char character) {
        this.character = character;
        System.out.println("DEBUG: Created new glyph for character: '" + character + "'");
    }

    /**
     * Implementation of the draw method.
     * Uses its intrinsic state (character) and
     * the extrinsic state (x, y) passed by the client.
     *
     */
    @Override
    public void draw(int x, int y) {
        // Stub simulating business logic
        System.out.println("Drawing char '" + character + "' at position (" + x + ", " + y + ")");
    }
}