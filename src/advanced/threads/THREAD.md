
# Threads, Multithreading and Virtual Threads

## 1. Threads

A **Thread** is an independent path of execution within a process. 
Java applications use threads to execute tasks concurrently.

Every Java application starts with at least one thread: the `main` thread.

### Creating Threads

There are two common ways to create and execute threads:

**Extending Thread:**

```java
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Running in a separate thread");
    }
}

MyThread thread = new MyThread();
thread.start();
```

**Implementing Runnable:**

```java
Runnable task = () -> System.out.println("Executing task");

Thread thread = new Thread(task);
thread.start();
```

Prefer `Runnable` when possible because it separates the task from the 
execution mechanism and allows the class to extend another class.

### Important Methods

| Method            | Description                              |
|-------------------|------------------------------------------|
| `start()`         | Starts a new thread and invokes `run()`  |
| `run()`           | Contains the task executed by the thread |
| `sleep()`         | Pauses the current thread temporarily    |
| `join()`          | Waits for another thread to finish       |
| `interrupt()`     | Requests interruption of a thread        |
| `isAlive()`       | Checks whether a thread is still running |
| `currentThread()` | Returns the currently executing thread   |

**Important:** Calling `run()` directly does not create a new thread. Calling `start()` does.

### Thread Lifecycle

A Java thread can have the following states:

- `NEW`: Created but not started.
- `RUNNABLE`: Ready to run or currently running.
- `BLOCKED`: Waiting to acquire a monitor lock.
- `WAITING`: Waiting indefinitely for another thread.
- `TIMED_WAITING`: Waiting for a specified period.
- `TERMINATED`: Execution has finished.

Java does not expose a separate `RUNNING` state. Running threads are included in `RUNNABLE`.

---

## 2. Multithreading

**Multithreading** is the ability to execute multiple threads within the same process.

Threads share the process memory, including the heap, but each thread has its own stack.

### Concurrency vs Parallelism

- **Concurrency:** Multiple tasks make progress during overlapping periods.
- **Parallelism:** Multiple tasks execute simultaneously, typically on different CPU cores.

Multithreading can improve responsiveness and performance, depending on the workload.

### Shared Data and Thread Safety

Because threads share memory, concurrent access to mutable data can cause race conditions.

Example:

```java
class Counter {
    private int count = 0;

    public void increment() {
        count++;
    }
}
```

If multiple threads call `increment()` simultaneously, updates can be lost.

### Synchronization

The `synchronized` keyword ensures that only one thread at a time can execute a synchronized block or method using the same monitor lock.

```java
class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }
}
```

### `Semaphore`

A `Semaphore` controls how many threads can access a resource at the same time.
It keeps a number of permits: `acquire()` takes a permit (waiting if none are
available), and `release()` returns one. Unlike `synchronized`, which allows
only one thread into a critical section at a time, a semaphore can allow a
fixed number of threads concurrently.

```java
import java.util.concurrent.Semaphore;

class ConnectionPool {
    private final Semaphore permits = new Semaphore(3);

    public void useConnection() throws InterruptedException {
        permits.acquire();
        try {
            // Use one of the three available connections.
        } finally {
            permits.release();
        }
    }
}
```

Use a semaphore to limit access to a fixed-size resource, such as a connection
pool. Put `release()` in a `finally` block so the permit is returned even if
the work fails. `acquire()` is interruptible, so handle or propagate
`InterruptedException`. A semaphore does not protect shared data by itself;
choose its permit count and scope to match the resource being controlled.

### `wait()`, `notify()` and `notifyAll()`

These methods let threads coordinate by waiting for a condition associated with
an object's monitor. They are methods of `Object`, so every Java object can be
used as a monitor. They are useful for low-level coordination, such as a
producer waiting until a buffer has space and a consumer waiting until it has
data.

- `wait()` releases the monitor and suspends the current thread until it is
  notified, interrupted, or (with the timed overload) its timeout expires.
- `notify()` wakes one arbitrarily chosen thread waiting on the same monitor.
- `notifyAll()` wakes all threads waiting on the same monitor; they must still
  reacquire the monitor, and then check whether their condition is true.

The calling thread must own that object's monitor. In practice, call these
methods inside a `synchronized` block or method on the same object; otherwise
Java throws `IllegalMonitorStateException`.

```java
class OneSlotBuffer {
    private String item;

    public synchronized void put(String value) throws InterruptedException {
        while (item != null) {
            wait(); // Releases this object's monitor while waiting.
        }
        item = value;
        notifyAll();
    }

    public synchronized String take() throws InterruptedException {
        while (item == null) {
            wait();
        }
        String value = item;
        item = null;
        notifyAll();
        return value;
    }
}
```

Always test the condition in a `while` loop, not an `if`: a thread can wake
without a notification (a spurious wakeup), or another thread may change the
condition before it reacquires the monitor. Notification is only a signal to
check the condition; it does not transfer the lock or guarantee the condition
is now true. `wait()` also releases only the monitor on which it is called.

Use `notify()` only when any one waiting thread can make progress and no other
waiter could be left blocked despite work being available. `notifyAll()` is
often the safer choice when multiple conditions or kinds of waiter share a
monitor, since the right waiter can proceed after waking and reacquiring the
lock. For most application code, prefer higher-level utilities such as
`BlockingQueue`, `CountDownLatch`, `Semaphore`, or `Condition` with
`Lock` instead of managing `wait`/`notify` directly.

`wait()` throws `InterruptedException`; handle it or declare it. It differs
from `sleep()`: sleeping does not release any monitor held by the thread.

### volatile

The `volatile` keyword guarantees visibility of changes to a variable across threads.

- Gets value from memory not cache.

```java
private volatile boolean running = true;
```

Important:
- Guarantees visibility.
- Establishes memory ordering guarantees.
- Does not make compound operations such as `count++` atomic.

### Atomic Classes

The `java.util.concurrent.atomic` package provides thread-safe operations without requiring explicit synchronization for common operations.

```java
AtomicInteger counter = new AtomicInteger(0);

counter.incrementAndGet();
```

Common classes:
- `AtomicInteger`
- `AtomicLong`
- `AtomicBoolean`
- `AtomicReference`

### ExecutorService

`ExecutorService` separates task submission from thread management.

Instead of manually creating threads, tasks are submitted to a managed thread pool.

```java
ExecutorService executor = Executors.newFixedThreadPool(3);

executor.submit(() -> {
    System.out.println("Task executed");
});

executor.shutdown();
```

Benefits:
- Thread reuse.
- Controlled concurrency.
- Better resource management.
- Separation between tasks and execution.

### Callable and Future

`Runnable` does not return a result, while `Callable` can return a value and throw checked exceptions.

```java
ExecutorService executor = Executors.newSingleThreadExecutor();

Callable<Integer> task = () -> 10 + 20;

Future<Integer> future = executor.submit(task);

Integer result = future.get();

executor.shutdown();
```

`Future.get()` waits for the task to complete and retrieves its result.

---

## 3. Virtual Threads (Java 21+)

**Virtual Threads** are lightweight threads introduced as a permanent feature in Java 21.

Unlike traditional platform threads, virtual threads are managed by the JVM rather than mapping directly to operating system threads.

The JVM schedules virtual threads onto a smaller number of platform threads, called carrier threads.

### Platform Threads vs Virtual Threads

| Platform Threads                | Virtual Threads                        |
|---------------------------------|----------------------------------------|
| Represented by OS threads       | Managed by the JVM                     |
| Relatively expensive            | Lightweight                            |
| Limited by OS resources         | Can support very large numbers         |
| Suitable for CPU-intensive work | Particularly useful for I/O-bound work |

### Creating Virtual Threads

**Using Thread.ofVirtual():**

```java
Thread thread = Thread.ofVirtual().start(() -> {
    System.out.println("Running in a virtual thread");
});
```

**Using Thread.startVirtualThread():**

```java
Thread.startVirtualThread(() -> {
    System.out.println("Hello from a virtual thread");
});
```

**Using Executors:**

```java
try (ExecutorService executor =
         Executors.newVirtualThreadPerTaskExecutor()) {

    executor.submit(() -> {
        System.out.println("Virtual thread task");
    });
}
```

The executor creates a new virtual thread for each submitted task.

### Why Virtual Threads Matter

Traditional thread pools are often used to limit the number of platform threads because they are relatively expensive.

Virtual threads make it practical to use a thread-per-task approach, even when applications handle thousands of concurrent I/O operations.

Examples:
- HTTP requests.
- Database operations.
- File access.
- Network communication.
- Other blocking I/O operations.

### Important Considerations

- Virtual threads are not faster threads; they are cheaper threads.
- They improve scalability for workloads involving blocking operations.
- They do not make CPU-intensive tasks execute faster.
- They should generally not be pooled; create one per task.
- They still require thread-safe code when accessing shared mutable data.
- Avoid using `synchronized` around long-running blocking operations when it can pin a virtual thread to its carrier thread.

### Pinning

Pinning occurs when a virtual thread cannot be unmounted from its carrier thread during certain blocking operations.

In Java 21 and Java 24, synchronized blocks or methods can cause pinning in some circumstances.

Java 24 improved virtual thread behavior by eliminating monitor-related pinning in the common synchronized blocking case.

---

## 4. Choosing the Right Approach

| Scenario                                   | Recommended Approach                   |
|--------------------------------------------|----------------------------------------|
| Simple independent task                    | Runnable                               |
| Task returning a result                    | Callable                               |
| Controlled execution with reusable threads | ExecutorService                        |
| CPU-intensive parallel processing          | Platform threads / bounded thread pool |
| Large number of concurrent I/O tasks       | Virtual threads                        |
| Shared mutable data                        | Synchronization / Atomic classes       |

## 5. Key Takeaways

- A thread represents an independent execution path.
- Multithreading allows multiple tasks to make progress concurrently.
- Threads share heap memory, which introduces synchronization challenges.
- `synchronized` protects critical sections.
- `volatile` ensures visibility, not atomicity.
- Atomic classes provide thread-safe operations.
- `ExecutorService` manages task execution and thread lifecycle.
- `Callable` and `Future` support asynchronous tasks with results.
- Virtual threads are lightweight JVM-managed threads.
- Virtual threads are particularly useful for highly concurrent I/O-bound applications.
- Virtual threads do not replace the need for synchronization or good concurrency design.

**Remember:** Virtual threads make concurrency more scalable, but they do not eliminate the complexity of concurrent programming.
