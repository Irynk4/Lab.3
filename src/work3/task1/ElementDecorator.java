package work3.task1;

/**
 * The abstract Decorator class.
 * Implements the same interface as the components it wraps.
 * Holds a reference to the Component object.
 *
 */
public abstract class ElementDecorator implements GraphicElement {

    /**
     * A reference to the wrapped object (Component or another Decorator).
     *
     */
    protected GraphicElement decoratedElement;

    /**
     * Constructor to pass the object being decorated.
     * @param decoratedElement The element to be wrapped.
     */
    public ElementDecorator(GraphicElement decoratedElement) {
        this.decoratedElement = decoratedElement;
    }

    /**
     * Delegates the draw() call to the wrapped object.
     * Concrete decorators will extend this behavior.
     */
    @Override
    public void draw() {
        decoratedElement.draw();
    }

    /**
     * Delegates the getDescription() call to the wrapped object.
     * Concrete decorators will augment this description.
     */
    @Override
    public String getDescription() {
        return decoratedElement.getDescription();
    }
}