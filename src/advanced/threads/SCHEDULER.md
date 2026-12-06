
# Thread Scheduling and Time-Sharing

### Thread Scheduler

The **Thread Scheduler** is responsible for deciding which thread gets CPU execution time.

In Java, thread scheduling is primarily handled by the operating system, while the JVM provides the abstraction for managing threads.

When multiple threads are ready to execute, the scheduler determines which one runs next.

Important points:
- Java does not guarantee a specific thread execution order.
- Thread scheduling depends on the operating system and JVM implementation.
- Thread priorities are hints, not execution guarantees.
- A thread can be interrupted or paused by the scheduler at any time.

### Time-Sharing Scheduling

**Time-Sharing** is a scheduling technique where the CPU is shared among multiple threads or processes.

Instead of allowing one thread to monopolize the CPU, the operating system allocates small periods of execution time called **time slices** or **quantums**.

When a thread's time slice expires, the scheduler may perform a context switch and allow another thread to execute.

### How It Works

Imagine three threads competing for a single CPU core:

- Thread A
- Thread B
- Thread C

The scheduler distributes CPU time among them.

Example:

```text
CPU Timeline (simplified)

| Thread A | Thread B | Thread C | Thread A | Thread B |
|----------|----------|----------|----------|----------|
    10ms       10ms       10ms       10ms       10ms
```

Each thread gets an opportunity to execute.

When a thread's time slice expires:
1. The operating system pauses its execution.
2. Its execution state is saved.
3. Another eligible thread is selected.
4. The CPU resumes execution from the selected thread's saved state.

This process is called a **Context Switch**.

### Context Switching

A context switch happens when the CPU stops executing one thread and switches to another.

The operating system needs to preserve information such as:
- CPU registers.
- Program counter.
- Stack pointer.
- Other execution state.

Context switching enables multiple threads to share CPU resources, but it also introduces overhead.

A high number of context switches can negatively affect performance.

### Time-Sharing vs Parallelism

These concepts are related but different.

**Time-Sharing:**
- Multiple threads share CPU time.
- Threads take turns executing.
- Can provide concurrency on a single CPU core.

**Parallelism:**
- Multiple threads execute simultaneously.
- Requires multiple execution resources, such as CPU cores.

For example:

```text
Single Core - Time-Sharing

Time --->

| Thread A | Thread B | Thread C | Thread A |


Multiple Cores - Parallel Execution

Core 1: | Thread A | Thread A | Thread A |
Core 2: | Thread B | Thread B | Thread B |
Core 3: | Thread C | Thread C | Thread C |
```

### Thread Yielding

Java provides `Thread.yield()` as a hint that the current thread is willing to give other threads an opportunity to execute.

```java
Thread.yield();
```

Important:
- It does not guarantee a context switch.
- The scheduler may ignore the hint.
- It should not be used as a synchronization mechanism.

### Thread Priority

Java threads have priorities ranging from 1 to 10.

```java
thread.setPriority(Thread.MAX_PRIORITY);
thread.setPriority(Thread.MIN_PRIORITY);
thread.setPriority(Thread.NORM_PRIORITY);
```

Constants:
- `MIN_PRIORITY`: 1
- `NORM_PRIORITY`: 5
- `MAX_PRIORITY`: 10

A higher priority may influence scheduling, depending on the operating system and JVM.

However, priority does not guarantee that a thread executes first or receives a specific amount of CPU time.

### Important Takeaways

- The operating system generally controls platform thread scheduling.
- Time-sharing distributes CPU execution time among competing threads.
- A time slice is a period during which a thread can execute.
- Context switching allows the CPU to switch between threads.
- Concurrency does not necessarily mean simultaneous execution.
- Parallelism means simultaneous execution on multiple processing resources.
- `Thread.yield()` is only a scheduling hint.
- Thread priorities are not reliable mechanisms for controlling execution order.
