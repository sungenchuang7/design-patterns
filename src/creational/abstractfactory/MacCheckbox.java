package creational.abstractfactory;

/** macOS-style Checkbox */
public class MacCheckbox implements Checkbox {
    private boolean checked = false;

    @Override
    public void render() {
        System.out.println("  [Rendering macOS Checkbox: rounded rectangle, blue tick, checked=" + checked + "]");
    }

    @Override
    public void toggle() {
        checked = !checked;
        System.out.println("  [macOS Checkbox toggled → " + checked + " with bounce animation]");
    }

    @Override
    public boolean isChecked() {
        return checked;
    }
}
