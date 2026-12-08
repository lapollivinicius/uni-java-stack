package advanced.threads;

public class Synchronized {

    public static final Object MONITOR = new Object();
    public static int count = 0;

    public static void main(String[] args) {

        Runnable r = () -> {
            for (int i = 0; i < 11; i++) {

                synchronized (MONITOR) {
                    count++;
                }

                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        };

        Thread t1 = new Thread(r);
        Thread t2 = new Thread(r);
        Thread t3 = new Thread(r);
        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(count);


    }


}
