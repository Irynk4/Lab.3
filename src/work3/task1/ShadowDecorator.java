package work3.task1;

/**
 * A Concrete Decorator B.
 * Adds "Shadow" functionality to the element.
 *
 */
public class ShadowDecorator extends ElementDecorator {

    /**
     * Constructor accepts the element to wrap.
     * @param decoratedElement The element to be wrapped.
     */
    public ShadowDecorator(GraphicElement decoratedElement) {
        super(decoratedElement);
    }

    /**
     * Extends the base draw() behavior.
     * Draws the shadow *before* calling draw() on the wrapped element,
     * so the shadow appears behind it.
     *
     */
    @Override
    public void draw() {
        drawShadow(); // 1. Add its own behavior (shadow)
        super.draw(); // 2. Draw the base element
    }

    /**
     * A private method that implements the shadow drawing logic (stub).
     *
     */
    private void drawShadow() {
        System.out.println("Adding: Shadow");
    }

    /**
     * Augments the base element's description.
     *
     */
    @Override
    public String getDescription() {
        return super.getDescription() + " with a shadow";
    }
}