package work3.task1;

/**
 * A Concrete Decorator A.
 * Adds "Border" functionality to the element.
 *
 */
public class BorderDecorator extends ElementDecorator {

    private int borderWidth; // Example of additional state

    /**
     * Constructor accepts the element to wrap and the border width.
     * @param decoratedElement The element to be wrapped.
     * @param borderWidth The width of the border.
     */
    public BorderDecorator(GraphicElement decoratedElement, int borderWidth) {
        super(decoratedElement);
        this.borderWidth = borderWidth;
    }

    /**
     * Extends the base draw() behavior.
     * First, it calls draw() on the wrapped element,
     * and then "draws" the border.
     *
     */
    @Override
    public void draw() {
        super.draw(); // 1. Draw the base element
        drawBorder(); // 2. Add its own behavior
    }

    /**
     * A private method that implements the border drawing logic (stub).
     *
     */
    private void drawBorder() {
        System.out.println("Adding: Border with width " + this.borderWidth + "px");
    }

    /**
     * Augments the base element's description.
     *
     */
    @Override
    public String getDescription() {
        return super.getDescription() + " with a border (" + this.borderWidth + "px)";
    }
}