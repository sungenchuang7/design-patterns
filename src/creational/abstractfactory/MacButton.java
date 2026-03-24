package creational.abstractfactory;

/** macOS-style Button */
public class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("  [Rendering macOS Button: rounded corners, SF Pro font, translucent]");
    }

    @Override
    public void onClick() {
        System.out.println("  [macOS Button click: plays haptic feedback, smooth spring animation]");
    }
}
