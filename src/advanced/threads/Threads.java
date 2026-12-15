package advanced.threads;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;

public class Threads {

    public static void main(String[] args) throws InterruptedException {

        // java runs at Main thread
        System.out.printf("[%s] this is the Main Thread \n", Thread.currentThread().getName());

        // creating a thread via extends
        Thread t1 = new MyThread();
        t1.start();

        // creating a thread via runnable interface
        // using lambda -> Runnable task = () -> System.out.println("This is a thread via runnable");
        Runnable task = new Runnable() {
            @Override
            public void run() {
                System.out.printf("[%s] This is a thread via runnable \n", Thread.currentThread().getName());
            }
        };

        // so, we can use a runnable to thread constructor
        Thread t2 = new Thread(task);
        t2.start();

        // counter
        Thread counter = new Thread(new Counter(2));
        counter.start();

        // JOIN -> it blocks Main thread until counter thread finish
        counter.join();

        // this will be executed when t3 finishes
        System.out.println("The end");

        // MONITOR LOCK
        MonitorLock m = new MonitorLock();

        Thread m1 = new Thread(m);
        Thread m2 = new Thread(m);

        m1.start();
        m2.start();

        m1.join();
        m2.join();

        System.out.println(m.count);

        // SEMAPHORE LOCK
        SemaphoreLock s1 = new SemaphoreLock();
        SemaphoreLock s2 = new SemaphoreLock();

        // COUNT DOWN LATCH - reduce until 0
        // same numbers of threads
        CountDownLatch countDownLatch = new CountDownLatch(2);

        s1.setCountDownLatch(countDownLatch);
        s2.setCountDownLatch(countDownLatch);

        s1.start();
        s2.start();

        // similar to .join() - but we can define some params, like a counter
        // this counter reduce until 0 and terminate thread
        countDownLatch.await();

        System.out.println(SemaphoreLock.count);
        System.out.println(SemaphoreLock.count2);

    }

    static class MyThread extends Thread {
        @Override
        public void run() {
            System.out.printf("[%s] This is a thread via extends \n", Thread.currentThread().getName());
        }
    }

    static class Counter implements Runnable {

        private final int TIMES;
        private int index;

        public Counter(int TIMES) {
            this.TIMES = TIMES;
        }

        @Override
        public void run() {
            while (index < Math.abs(TIMES)) {
                System.out.printf("[%s] %d\n", Thread.currentThread().getName(), index);

                index++;

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        }
    }

    static class MonitorLock implements Runnable {

        private static int count = 0;
        private static final Object LOCK = new Object();

        @Override
        public void run() {
            while (count < 20) {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                synchronized (LOCK) {
                    counter();
                }

            }
        }

        private void counter() {
            System.out.printf("[%s] - %d\n", Thread.currentThread().getName(), count++);
        }

    }

    static class SemaphoreLock extends Thread {

        private static int count = 0;
        private static int count2 = 0;
        private static final Semaphore permition = new Semaphore(2);
        private CountDownLatch countDownLatch;

        public void setCountDownLatch(CountDownLatch countDownLatch) {
            this.countDownLatch = countDownLatch;
        }

        @Override
        public void run() {
            while (count < 20) {
                try {
                    Thread.sleep(300);
                    permition.acquire();
                    counter();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } finally {
                    permition.release();
                }
            }

            // count--
            countDownLatch.countDown();
        }

        private void counter() {
            System.out.printf("[%s] - %d\n", Thread.currentThread().getName(), count++);
        }
    }



}
