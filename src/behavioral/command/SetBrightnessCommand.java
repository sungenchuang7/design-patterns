package behavioral.command;

/**
 * Command: Set brightness — stores the PREVIOUS brightness so undo() restores
 * it.
 * This is the classic undo pattern: store enough state to reverse the action.
 */
public class SetBrightnessCommand implements Command {
    private final Light light;
    private final int newBrightness;
    private int previousBrightness; // captured at execute() time for undo

    public SetBrightnessCommand(Light light, int brightness) {
        this.light = light;
        this.newBrightness = brightness;
    }

    @Override
    public void execute() {
        previousBrightness = light.getBrightness(); // save current state before changing
        light.setBrightness(newBrightness);
    }

    @Override
    public void undo() {
        light.setBrightness(previousBrightness); // restore what we saved
    }

    @Override
    public String getDescription() {
        return "Set " + light.getLocation() + " brightness to " + newBrightness + "%";
    }
}
