package exercises.exercise_100;

import java.util.Locale;
import java.util.ResourceBundle;

public class Main {

    public static void main(String[] args) {
        greetings(Integer.parseInt(args[0]));
    }

    public static void greetings(int n) {
        Locale locale = switch (n) {
            case 1 -> Locale.of("pt", "BR");
            case 2 -> Locale.of("en", "US");
            default -> Locale.getDefault();
        };
        ResourceBundle bundle = ResourceBundle.getBundle(
                "exercises.exercise_100.Messages",
                locale
        );
        System.out.println(bundle.getString("greetings"));
    }

}
