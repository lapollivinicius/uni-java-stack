package advanced.threads.exercises.exercise_03;

import java.util.Queue;

public class Producer implements Runnable {

    private final Queue<Integer> queue;
    private static final int LIMIT = 10;
    private static int count = 0;

    public Producer(Queue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                producer();
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private void producer() throws InterruptedException {
        synchronized (queue) {
            while (queue.size() >= LIMIT) {
                queue.wait();
                System.out.printf("\033[31m[%s]\033[0m producer resumed\n", Thread.currentThread().getName());
            }

            int value = count++;
            queue.add(value);
            queue.notifyAll();
            System.out.println(queue);

            System.out.printf("\033[31m[%s]\033[0m produced %d\n", Thread.currentThread().getName(), value);
        }
    }
}
