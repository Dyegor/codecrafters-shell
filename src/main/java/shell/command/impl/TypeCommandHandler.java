package shell.command.impl;

import shell.builtin.BuiltinRegistry;
import shell.command.CommandHandler;

import java.io.File;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

public class TypeCommandHandler implements CommandHandler {

    private final BuiltinRegistry builtinRegistry = new BuiltinRegistry();

    @Override
    public boolean handle(String command) {
        String commandName = command.substring(5);

        if (builtinRegistry.isBuiltin(commandName)) {
            System.out.println(commandName + " is a shell builtin");
            return true;
        }

        String executablePath = findExecutablePath(commandName);

        if (nonNull(executablePath)) {
            System.out.println(commandName + " is " + executablePath);
        } else {
            System.out.println(commandName + ": not found");
        }

        return true;
    }

    private String findExecutablePath(String commandName) {
        String path = System.getenv("PATH");

        if (isNull(path) || path.isBlank()) {
            return null;
        }

        String[] pathDirs = path.split(File.pathSeparator);

        for (String pathDir : pathDirs) {
            File file = new File(pathDir, commandName);

            if (file.exists() && file.canExecute()) {
                return file.getAbsolutePath();
            }
        }

        return null;
    }
}
