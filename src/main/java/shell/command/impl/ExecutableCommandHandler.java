package shell.command.impl;

import shell.command.CommandHandler;

import java.io.File;
import java.io.IOException;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

public class ExecutableCommandHandler implements CommandHandler {

    @Override
    public boolean handle(String command) throws IOException {
        if (nonNull(getExecutable(command))) {
            Process process = Runtime.getRuntime().exec(command.split(" "));
            process.getInputStream().transferTo(System.out);
        } else {
            System.out.println(command + ": command not found");
        }

        return true;
    }

    private String getExecutable(String command) {
        String exec = command.trim().split("\\s+", 2)[0];

        String path = System.getenv("PATH");

        if (isNull(path) || path.isBlank()) {
            return null;
        }

        String[] pathDirs = path.split(File.pathSeparator);

        for (String pathDir : pathDirs) {
            File file = new File(pathDir, exec);

            if (file.exists() && file.canExecute()) {
                return file.getAbsolutePath();
            }
        }

        return null;
    }
}
