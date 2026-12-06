package advanced.threads;

public class Threads {

    public static void main(String[] args) {

        // creating a thread via extends
        Thread thread = new MyThread();
        thread.start();

        // task via main thread
        System.out.println("this is the Main Thread");

        // creating a thread via runnable interface
        Runnable task = new Runnable() {
            @Override
            public void run() {
                System.out.println("This is a thread via runnable");
            }
        };
        // using lambda -> Runnable task = () -> System.out.println("This is a thread via runnable");
        Thread threadViaRunnable = new Thread(task);
        threadViaRunnable.start();

    }

    static class MyThread extends Thread {
        @Override
        public void run() {
            System.out.println("This is a thread via extends");
        }
    }

}
