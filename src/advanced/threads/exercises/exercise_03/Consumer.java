package advanced.threads.exercises.exercise_03;

import java.util.Queue;

public class Consumer implements Runnable {

    private final Queue<Integer> queue;

    public Consumer(Queue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            consumer(queue.poll());
        }
    }

    private void consumer(int value) {
        value *= 2;
        System.out.printf("[%s] %d", Thread.currentThread().getName(), value);
    }
}
