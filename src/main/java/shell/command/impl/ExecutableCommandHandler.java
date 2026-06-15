package shell.command.impl;

import shell.PathExecutor;
import shell.command.CommandHandler;

import java.io.IOException;

import static java.util.Objects.nonNull;

public class ExecutableCommandHandler implements CommandHandler {

    private final PathExecutor pathExecutor = new PathExecutor();

    @Override
    public boolean handle(String command) throws IOException {
        if (nonNull(pathExecutor.findExecutablePath(command))) {
            Process process = Runtime.getRuntime().exec(command.split(" "));
            process.getInputStream().transferTo(System.out);
        } else {
            System.out.println(command + ": command not found");
        }

        return true;
    }
}
