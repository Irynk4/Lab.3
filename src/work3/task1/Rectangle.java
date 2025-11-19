package work3.task1;

/**
 * A Concrete Component.
 * Implements the basic "Rectangle" graphic element.
 *
 */
public class Rectangle implements GraphicElement {

    @Override
    public void draw() {
        // Stub simulating business logic
        System.out.println("Drawing: Base Rectangle");
    }

    @Override
    public String getDescription() {
        return "Base Rectangle";
    }
}