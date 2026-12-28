package advanced.threads.exercises.exercise_06;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {

        Printer printer = new Printer();

        try (ExecutorService executor = Executors.newCachedThreadPool()) {
            while (printer.getCount() <= 40) {
                executor.submit(printer::printDocument);
            }
        }

        System.out.println(printer.getCount());

    }

}
