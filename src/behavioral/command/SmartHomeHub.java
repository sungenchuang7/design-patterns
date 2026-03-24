package behavioral.command;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * INVOKER — SmartHomeHub
 *
 * The invoker holds and executes commands. It knows nothing about
 * what the commands actually do — it just calls execute() and undo().
 *
 * It also maintains a history stack for undo, and supports
 * macros (a named list of commands to execute as one unit).
 */
public class SmartHomeHub {

    // History stack: commands that have been executed (can be undone)
    private final Deque<Command> history = new ArrayDeque<>();

    /**
     * Execute a command and add it to history for potential undo.
     */
    public void execute(Command command) {
        System.out.println("[Hub] Executing: " + command.getDescription());
        command.execute();
        history.push(command); // push to top of undo stack
    }

    /**
     * Undo the most recently executed command.
     */
    public void undo() {
        if (history.isEmpty()) {
            System.out.println("[Hub] Nothing to undo.");
            return;
        }
        Command lastCommand = history.pop();
        System.out.println("[Hub] Undoing: " + lastCommand.getDescription());
        lastCommand.undo();
    }

    /**
     * Execute a macro — a list of commands as one named action.
     * Each command in the macro is added to history, so undo works step by step.
     */
    public void executeMacro(String macroName, List<Command> commands) {
        System.out.println("[Hub] Running macro: '" + macroName + "'");
        for (Command cmd : commands) {
            execute(cmd);
        }
    }

    public int getHistorySize() {
        return history.size();
    }
}
