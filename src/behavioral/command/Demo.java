package behavioral.command;

import java.util.List;

/**
 * COMMAND PATTERN — Demo
 *
 * Smart home hub controlling lights with full undo support.
 */
public class Demo {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        COMMAND PATTERN DEMO          ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // Receivers (the real devices)
        Light livingRoom = new Light("Living Room");
        Light bedroom = new Light("Bedroom");
        Light kitchen = new Light("Kitchen");

        // Invoker (the hub)
        SmartHomeHub hub = new SmartHomeHub();

        // ─────────────────────────────────────────────────────────────────
        // 1. Basic execute and undo
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Basic commands ──");
        hub.execute(new TurnOnLightCommand(livingRoom));
        hub.execute(new TurnOnLightCommand(bedroom));
        hub.execute(new SetBrightnessCommand(livingRoom, 60));

        System.out.println();
        System.out.println("── Undo last command (brightness change) ──");
        hub.undo(); // restores living room brightness to 100

        System.out.println();
        System.out.println("── Undo again (turned off bedroom) ──");
        hub.undo(); // turns bedroom back off

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // 2. Macro: "Movie Mode" — several commands as one named action
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Macro: Movie Mode ──");
        hub.executeMacro("Movie Mode", List.of(
                new TurnOffLightCommand(bedroom),
                new SetBrightnessCommand(livingRoom, 20),
                new TurnOnLightCommand(kitchen),
                new SetBrightnessCommand(kitchen, 30)));

        System.out.println();

        // ─────────────────────────────────────────────────────────────────
        // 3. Undo the entire macro step by step
        // ─────────────────────────────────────────────────────────────────
        System.out.println("── Undoing Movie Mode (step by step) ──");
        hub.undo(); // kitchen brightness
        hub.undo(); // kitchen on
        hub.undo(); // living room brightness
        hub.undo(); // bedroom off

        System.out.println();
        System.out.println("History size: " + hub.getHistorySize() + " commands remain.");

        System.out.println();
        System.out.println("Key insight: Hub never imports Light, TurnOnLightCommand, etc.");
        System.out.println("It only knows about the Command interface. Adding a new device");
        System.out.println("(thermostat, door lock) = add new Command class. Zero hub changes. ✅");
    }
}
