package shell;

import java.io.File;

import static java.util.Objects.isNull;

public class PathExecutor {

    private final String path = System.getenv("PATH");

    public PathExecutor() {
    }

    public String findExecutablePath(String commandName) {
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
