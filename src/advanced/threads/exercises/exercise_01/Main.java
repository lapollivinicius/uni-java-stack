package advanced.threads.exercises.exercise_01;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        OrderQueue queue = new OrderQueue();

        queue.add(new Order(1, "john", 100.00, Status.PENDING));
        queue.add(new Order(2, "john", 100.00, Status.PENDING));
        queue.add(new Order(3, "john", 100.00, Status.PENDING));
        queue.add(new Order(4, "john", 100.00, Status.PENDING));
        queue.add(new Order(5, "john", 100.00, Status.COMPLETED));

        OrderProcessor processor = new OrderProcessor(queue);

        Thread t1 = new Thread(processor);
        t1.start();
        Thread t2 = new Thread(processor);
        t2.start();

    }

}
