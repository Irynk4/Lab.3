package work3.task1;

/**
 * A Concrete Component.
 * Implements the basic "Circle" graphic element.
 *
 */
public class Circle implements GraphicElement {

    @Override
    public void draw() {
        // Stub simulating business logic
        System.out.println("Drawing: Base Circle");
    }

    @Override
    public String getDescription() {
        return "Base Circle";
    }
}