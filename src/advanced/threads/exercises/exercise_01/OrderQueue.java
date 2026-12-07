package advanced.threads.exercises.exercise_01;

import java.util.*;

public class OrderQueue {

    private final Queue<Order> queue;

    public OrderQueue() {
        this.queue = new LinkedList<>();
    }

    public synchronized void add(Order order) {
        if (!order.getStatus().equals(Status.PENDING)) return;
        queue.add(order);
    }

    public synchronized Order getNextOrder() {
        return queue.poll();
    }

}
