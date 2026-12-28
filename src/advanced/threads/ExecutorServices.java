package advanced.threads;

import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class ExecutorServices {

    public static void main(String[] args) throws InterruptedException, ExecutionException {

        // Use Executors to "fabricate" threads
        ExecutorService thread = Executors.newSingleThreadExecutor();

        // submit with a runnable to execute
        // executor can receive more runnable but execution depends on how much threads have
        // returns a future
        thread.submit(() -> System.out.println("hello"));

        // similar to submit but it is without return
        thread.execute(() -> System.out.println("hello"));

        // terminate thread, closes thread - but runnable in thread is running
        thread.shutdown();

        // terminate thread and return runnables that could not be executed
        List<Runnable> runnablecouldNotExecuted = thread.shutdownNow();

        // blocked thread until threads finishes - similar to join
        // receive an timeout (max waiting) and return t/f if timeout was end before task finishes
        boolean timeout = thread.awaitTermination(100, TimeUnit.MILLISECONDS);

        // create a pool of threads
        // usually the same numbers of cores is used
        ExecutorService pool = Executors.newFixedThreadPool(5);

        // dynamic amount
        // can resized according runnable amount
        ExecutorService dynamicPool = Executors.newCachedThreadPool();

        // schedule thread
        ScheduledExecutorService schredule = Executors.newScheduledThreadPool(2);

        // this executor can schedule some runnable according with time and delay
        schredule.schedule(() -> System.out.println("hello"), 3, TimeUnit.SECONDS);
        schredule.shutdown();

        // FUTURE - similar to promise in JS
        StringJoiner runnable = new StringJoiner(List.of("A", "B", "C"));

        // submit can return a future and we can get from runnable
        Future<?> future = pool.submit(runnable);

        // use .get() to receive
        future.get();

        System.out.println(runnable.result);
        pool.shutdown();

        // future with callable
        StringJoinerCallable callable = new StringJoinerCallable(List.of("A", "B", "C", "D"));

        // future<same type from callable>
        Future<?> string = dynamicPool.submit(callable);

        // "get" gets the callable return
        System.out.println(string.get());

        // get and submit with callable can throws exceptions

        // FUTURE TASK - we can pass a callable to param
        FutureTask<String> task = new FutureTask<>(new StringJoinerCallable(List.of("D", "C", "B", "A")));
        dynamicPool.submit(task);
        System.out.println(task.get());

        dynamicPool.shutdown();

    }

    static class StringJoiner implements Runnable {

        List<String> strings;
        String result;

        public StringJoiner(List<String> strings) {
            this.strings = strings;
        }

        @Override
        public void run() {
            this.result = strings.stream().collect(Collectors.joining());
        }
    }

    static class StringJoinerCallable implements Callable<String> {

        List<String> strings;

        public StringJoinerCallable(List<String> strings) {
            this.strings = strings;
        }

        @Override
        public String call() throws Exception {
            return strings.stream().collect(Collectors.joining());
        }
    }
}
