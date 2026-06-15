package shell.command.impl;

import shell.command.CommandHandler;

public class EchoCommandHandler implements CommandHandler {

    @Override
    public boolean canHandle(String command) {
        return command.startsWith("echo");
    }

    @Override
    public boolean handle(String command) {
        System.out.println(command.substring(5));
        return true;
    }
}
