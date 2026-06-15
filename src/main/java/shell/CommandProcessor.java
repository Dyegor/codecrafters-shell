package shell;

import shell.command.CommandHandler;
import shell.command.impl.EchoCommandHandler;
import shell.command.impl.ExecutableCommandHandler;
import shell.command.impl.ExitCommandHandler;
import shell.command.impl.TypeCommandHandler;

import java.util.Map;

public class CommandProcessor {

    private final Map<String, CommandHandler> handlers = Map.of(
            "exit", new ExitCommandHandler(),
            "type", new TypeCommandHandler(),
            "echo", new EchoCommandHandler()
    );

    public boolean process(String command) {
        CommandHandler handler = handlers.get(command.toLowerCase().substring(0, 4));

        if (handler == null) {
            handler = new ExecutableCommandHandler();
        }

        return handler.handle(command);
    }
}
