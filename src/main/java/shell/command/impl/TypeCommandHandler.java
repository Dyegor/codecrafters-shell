package shell.command.impl;

import enums.BuiltinTypes;
import shell.PathExecutor;
import shell.command.CommandHandler;

import static java.util.Objects.nonNull;

public class TypeCommandHandler implements CommandHandler {

    private final PathExecutor pathExecutor = new PathExecutor();

    @Override
    public boolean handle(String command) {
        String commandName = command.substring(5);

        if (BuiltinTypes.isBuiltin(commandName)) {
            System.out.println(commandName + " is a shell builtin");
            return true;
        }

        String executablePath = pathExecutor.findExecutablePath(commandName);

        if (nonNull(executablePath)) {
            System.out.println(commandName + " is " + executablePath);
        } else {
            System.out.println(commandName + ": not found");
        }

        return true;
    }
}
