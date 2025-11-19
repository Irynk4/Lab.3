package work3.task2;

import java.util.HashMap;
import java.util.Map;

/**
 * The Flyweight Factory.
 * Creates and manages flyweight objects.
 * Ensures that flyweights are shared properly.
 *
 */
public class GlyphFactory {

    /**
     * The pool (cache) for storing already created flyweights.
     * The key is the character (intrinsic state), and the value is the glyph object.
     */
    private Map<Character, Glyph> glyphPool = new HashMap<>();

    /**
     * Method to get a glyph.
     * If a glyph for character 'c' already exists in the pool, it returns it.
     * If not, it creates a new one, adds it to the pool, and returns it.
     *
     * @param c The character for which the glyph is needed.
     * @return A Glyph object (either new or from the cache).
     */
    public Glyph getGlyph(char c) {
        // computeIfAbsent is an elegant way to implement the logic:
        // "get if present, or create, put, and return if absent"
        return glyphPool.computeIfAbsent(c, key -> new CharacterGlyph(key));
    }

    /**
     * Helper method to check the pool size (for demonstration).
     * @return The number of unique glyphs in memory.
     */
    public int getPoolSize() {
        return glyphPool.size();
    }
}