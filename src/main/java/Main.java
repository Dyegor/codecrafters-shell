import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean shouldBeRunning = true;
        while (shouldBeRunning) {
            System.out.print("$ ");
            String command = scanner.nextLine();

            if (command.equalsIgnoreCase("exit")) {
                shouldBeRunning = false;
                break;
            }

            System.out.println(command + ": command not found");
        }
    }
}
