package shell.command.impl;

import shell.builtin.BuiltinRegistry;
import shell.command.CommandHandler;

public class TypeCommandHandler implements CommandHandler {

    private final BuiltinRegistry builtinRegistry = new BuiltinRegistry();

    @Override
    public boolean canHandle(String command) {
        return command.startsWith("type");
    }

    @Override
    public boolean handle(String command) {
        String commandName = command.substring(5);

        if (builtinRegistry.isBuiltin(commandName)) {
            System.out.println(commandName + " is a shell builtin");
        } else {
            System.out.println(commandName + ": not found");
        }

        return true;
    }
}
