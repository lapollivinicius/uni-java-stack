package advanced.threads.exercises.exercise_03;

import java.util.Queue;

public class Producer implements Runnable {

    private final Queue<Integer> queue;

    public Producer(Queue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        int count = 0;
        while (true) {
            producer(count++);
        }
    }

    private void producer(int value) {
        queue.add(value);
    }
}
