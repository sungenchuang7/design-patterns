package creational.abstractfactory;

/** Windows-style Checkbox */
public class WindowsCheckbox implements Checkbox {
    private boolean checked = false;

    @Override
    public void render() {
        System.out.println("  [Rendering Windows Checkbox: square border, checkmark when checked=" + checked + "]");
    }

    @Override
    public void toggle() {
        checked = !checked;
        System.out.println("  [Windows Checkbox toggled → " + checked + "]");
    }

    @Override
    public boolean isChecked() {
        return checked;
    }
}
