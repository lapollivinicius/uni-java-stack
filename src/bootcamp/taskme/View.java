package bootcamp.taskme;

import java.util.Objects;
import java.util.Scanner;

public class View {

    public static final Scanner scanner = new Scanner(System.in);

    public static String input() {
        System.out.print("\033[0;34m> \033[0m");
        return scanner.nextLine();
    }

    public static void render(String text) {
        if (Objects.isNull(text)) return;
        System.out.println(text);
    }

    public static void exit() {
        System.out.println("\033[0;35mexiting...\033[0m");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.exit(0);
    }

    public static String success(String text) {
        return String.format("\033[0;32m✓ %s\033[0m", text);
    }

    public static String error(String text) {
        return String.format("\033[0;31m✖ %s\033[0m", text);
    }

}
