package advanced.threads;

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

}
