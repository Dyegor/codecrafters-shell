package shell.command;

import java.io.IOException;

public interface CommandHandler {

    boolean handle(String command) throws IOException;
}
