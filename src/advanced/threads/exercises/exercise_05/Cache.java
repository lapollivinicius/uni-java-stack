package advanced.threads.exercises.exercise_05;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Cache {

    // we can use a collection that handle with concurrency - lock is useless
    private final ConcurrentHashMap<String, String> data = new ConcurrentHashMap<>();

    // we can use ReadWriteLock - to allow read more and write less
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public Cache() {}

    public static Cache getInstance() {
        return new Cache();
    }

    public String get(String key) {
        lock.readLock().lock();
        try {
            return data.get(key);
        } finally {
            lock.readLock().unlock();
        }
    }

    public void set(String key, String value) {
        lock.writeLock().lock();
        try {
            data.put(key, value);
        } finally {
            lock.writeLock().lock();
        }
    }
}
