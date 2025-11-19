package work3.task1;

/**
 * The Component interface for the Decorator pattern.
 * Defines the common methods for all graphic elements,
 * both basic and decorated.
 *
 */
public interface GraphicElement {

    /**
     * Method for "drawing" the element (a stub).
     *
     */
    void draw();

    /**
     * Method to get a text description of the element and its decorations.
     *
     * @return A text description.
     */
    String getDescription();
}