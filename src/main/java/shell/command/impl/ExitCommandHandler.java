package shell.command.impl;

import shell.command.CommandHandler;

public class ExitCommandHandler implements CommandHandler {

    @Override
    public boolean canHandle(String command) {
        return command.equalsIgnoreCase("exit");
    }

    @Override
    public boolean handle(String command) {
        return false;
    }
}