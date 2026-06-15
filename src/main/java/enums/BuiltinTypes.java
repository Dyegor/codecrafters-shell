package enums;

import java.util.Arrays;

public enum BuiltinTypes {
    ECHO,
    EXIT,
    TYPE;

    public static boolean isBuiltin(String commandName) {
        return Arrays.stream(BuiltinTypes.values())
                .anyMatch(type -> type.name().equalsIgnoreCase(commandName));
    }
}
