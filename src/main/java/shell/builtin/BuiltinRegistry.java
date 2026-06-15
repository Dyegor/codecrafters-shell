package shell.builtin;

import enums.BuiltinTypes;

import java.util.Arrays;

public class BuiltinRegistry {

    public boolean isBuiltin(String commandName) {
        return Arrays.stream(BuiltinTypes.values())
                .anyMatch(type -> type.name().equalsIgnoreCase(commandName));
    }
}