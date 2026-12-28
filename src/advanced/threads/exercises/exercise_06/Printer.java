package advanced.threads.exercises.exercise_06;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Printer {

    private int count = 0;
    private final Lock lock = new ReentrantLock();

    public void printDocument() {
        lock.lock();
        try {
            System.out.println(Thread.currentThread().getName() + "->" + count++);
        } finally {
            lock.unlock();
        }
    }

    public int getCount() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }

}
