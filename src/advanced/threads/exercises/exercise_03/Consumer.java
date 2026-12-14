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
            try {
                consumer();
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private void consumer() throws InterruptedException {
        synchronized (queue) {

            while (queue.isEmpty()) {
                queue.wait();
                System.out.printf("\033[31m[%s]\033[0m consumer resumed\n", Thread.currentThread().getName());
            }

            int value = queue.poll();
            queue.notifyAll();
            System.out.printf("\033[33m[%s]\033[0m consumed %d\n", Thread.currentThread().getName(), value);
        }

    }
}
