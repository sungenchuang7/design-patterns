package behavioral.command;

/**
 * COMMAND INTERFACE
 *
 * Encapsulates a request as an object.
 * Having execute() AND undo() enables a full undo/redo history.
 *
 * This pattern is the backbone of:
 * - Undo/redo systems (text editors, Photoshop)
 * - Job queues (Runnable IS a command — execute() only)
 * - Macro recording (record a sequence, replay it)
 * - Transaction rollback (undo())
 * - Scheduled tasks
 *
 * UML:
 *
 * «interface»
 * Command
 * ──────────────────
 * + execute()
 * + undo()
 * △
 * ├── TurnOnLightCommand
 * ├── TurnOffLightCommand
 * ├── SetThermostatCommand
 * └── LockDoorCommand
 *
 * SmartHomeHub (Invoker) ──holds──► Command[] history
 */
public interface Command {
    void execute();

    void undo();

    String getDescription();
}
