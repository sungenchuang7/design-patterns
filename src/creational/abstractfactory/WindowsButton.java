package creational.abstractfactory;

/** Windows-style Button */
public class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("  [Rendering Windows Button: flat, rectangular, Segoe UI font]");
    }

    @Override
    public void onClick() {
        System.out.println("  [Windows Button click: plays Fluent Design ripple animation]");
    }
}
