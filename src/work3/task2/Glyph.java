package work3.task2;

/**
 * The Flyweight interface.
 * Declares a method for operations that use extrinsic state (context).
 *
 */
public interface Glyph {

    /**
     * Method to draw the glyph (character) at specific coordinates.
     *
     * @param x The X coordinate (extrinsic state).
     * @param y The Y coordinate (extrinsic state).
     */
    void draw(int x, int y);
}