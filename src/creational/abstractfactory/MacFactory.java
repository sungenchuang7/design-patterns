package creational.abstractfactory;

/**
 * CONCRETE FACTORY: macOS
 * Creates macOS-style UI components. Mix a WindowsButton with a MacCheckbox?
 * That would look terrible — the Abstract Factory prevents this mismatch.
 */
public class MacFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}
