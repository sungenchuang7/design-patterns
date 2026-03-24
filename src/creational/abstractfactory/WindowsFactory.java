package creational.abstractfactory;

/**
 * CONCRETE FACTORY: Windows
 * Creates Windows-style UI components (Button + Checkbox).
 * This factory guarantees: all components it creates are visually consistent.
 */
public class WindowsFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}
