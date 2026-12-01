package exercises.exercise_36;

public class Main {

    public static void main(String[] args) {

        String result = upperCase("jorge is cool", "jor");
        System.out.println(result);

    }

    public static String upperCase(String string, String part) {
        return string.replace(part, part.toUpperCase());
    }

}
