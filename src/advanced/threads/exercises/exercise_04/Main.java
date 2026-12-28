package advanced.threads.exercises.exercise_04;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) throws Exception {

        try (ExecutorService executor = Executors.newFixedThreadPool(10)) {

            Counter counter = new Counter();

            List<FutureTask<Integer>> tasks = Stream
                    .generate(() -> new FutureTask<Integer>(counter))
                    .limit(30)
                    .toList();

            tasks.forEach(executor::submit);

            for (int i = 0; i < tasks.size(); i++) {
                FutureTask<Integer> task = tasks.get(i);
                Integer count = task.get();
                System.out.println(i + " -> " + count);
            }

            System.out.println("count is " + counter);


        }


    }

}
