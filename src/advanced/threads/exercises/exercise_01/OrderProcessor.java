package advanced.threads.exercises.exercise_01;

public class OrderProcessor implements Runnable {

    private final OrderQueue queue;

    public OrderProcessor(OrderQueue queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        Order currentOrder = queue.getNextOrder();
        while (currentOrder != null) {
            try {
                currentOrder.setStatus(Status.PROCESSING);
                Thread.sleep(500);
                currentOrder.setStatus(Status.COMPLETED);
                System.out.printf("[%s] processed order #%d... \n", Thread.currentThread().getName(), currentOrder.getId());
                currentOrder = queue.getNextOrder();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
