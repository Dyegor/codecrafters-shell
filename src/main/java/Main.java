import enums.BuiltinTypes;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");
            String command = scanner.nextLine();

            if (command.equalsIgnoreCase("exit")) {
                break;
            }

            if (command.startsWith("type")) {
                String commandName = command.substring(5);

                if (Arrays.stream(BuiltinTypes.values())
                        .anyMatch(type -> type.name().equalsIgnoreCase(commandName))) {
                    System.out.println(commandName + " is a shell builtin");
                } else {
                    System.out.println(commandName + ": command not found");
                }
                continue;
            }

            if (command.startsWith("echo")) {
                System.out.println(command.substring(5));
                continue;
            }

            System.out.println(command + ": command not found");
        }
    }}
