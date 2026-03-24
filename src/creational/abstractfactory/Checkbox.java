package creational.abstractfactory;

/**
 * ABSTRACT PRODUCT B: Checkbox
 *
 * Every UI factory also produces a Checkbox.
 * The family relationship is: Button + Checkbox made by the SAME factory
 * will always be visually consistent (both Windows-style or both Mac-style).
 */
public interface Checkbox {
    void render();

    void toggle();

    boolean isChecked();
}
