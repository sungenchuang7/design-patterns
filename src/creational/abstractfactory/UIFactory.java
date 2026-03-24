package creational.abstractfactory;

/**
 * ABSTRACT FACTORY: UIFactory
 *
 * Declares the creation methods for each distinct product (Button, Checkbox).
 * Each concrete factory (Windows/Mac) implements this to produce its own
 * family.
 *
 * Key difference from Factory Method:
 * Factory Method: creates ONE product type
 * Abstract Factory: creates a FAMILY of related products (Button + Checkbox +
 * ...)
 * and guarantees they all belong to the same visual family
 */
public interface UIFactory {

    /** Create a platform-appropriate button. */
    Button createButton();

    /** Create a platform-appropriate checkbox. */
    Checkbox createCheckbox();
}
