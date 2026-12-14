package advanced.threads.exercises.exercise_03;

import java.util.LinkedList;
import java.util.Queue;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Queue<Integer> numbers = new LinkedList<>();

        Thread p1 = new Thread(new Producer(numbers));
        Thread c1 = new Thread(new Consumer(numbers));

        Thread p2 = new Thread(new Producer(numbers));
        Thread c2 = new Thread(new Consumer(numbers));

        Thread p3 = new Thread(new Producer(numbers));
        Thread c3 = new Thread(new Consumer(numbers));

        p1.setName("PRODUCER-0");
        c1.setName("CONSUMER-0");
        p2.setName("PRODUCER-1");
        c2.setName("CONSUMER-1");
        p3.setName("PRODUCER-2");
        c3.setName("CONSUMER-2");

        p1.start();
        // p2.start();
        // p3.start();

        c1.start();
        c2.start();
        c3.start();

    }


}
