package exercises.exercise_34;

public class Main {

    private static int number;

    Main() {
        number++;
        System.out.println(number);
    }

    static void inc() {
        number++;
    }

    static void dec() {
        number--;
    }

    static int number() {
        return number;
    }

    public static void main(String[] args)  {
        Main myClass = new Main();

        Main.inc();

        System.out.println(Main.number());

        Main.dec();
        Main.dec();

        System.out.println(Main.number());

    }

}
