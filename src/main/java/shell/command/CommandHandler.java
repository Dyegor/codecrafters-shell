package shell.command;

public interface CommandHandler {

    boolean canHandle(String command);

    boolean handle(String command);
}
