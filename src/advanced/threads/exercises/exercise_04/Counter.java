package advanced.threads.exercises.exercise_04;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Counter implements Callable<Integer> {

    // int count = 0;

    // we can use a class that handle with concurrency
    // atomic classes
    private static final AtomicInteger count = new AtomicInteger();

    // LOCK synchronized - dont guarantee order
    private final Lock lock = new ReentrantLock();

    // CONDITION
    private final Condition condition = lock.newCondition();

    @Override
    public Integer call() throws Exception {
        Thread.sleep(100);

        // lock the risk area
        lock.lock();
        try {

            // this method is similar to .wait() - open risk area until notify
            condition.await();

            // return ++count;
            // we can use methods to math operations
            return count.getAndIncrement();
        } finally {

            // always unlock
            lock.unlock();

            // this method is similar to .notifyAll()
            condition.signalAll();
        }

    }
}
