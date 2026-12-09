package bootcamp.racing;

import java.util.List;

public class Car extends Thread {

    private final int MAX_ACCELERATE = 5;
    private final int distance;
    private int traveled = 0;
    private final char car;

    private static Object LOCK = new Object();
    private static int position;

    public Car(int distance, char car) {
        this.distance = distance;
        this.car = car;
    }

    @Override
    public void run() {
        while (traveled < distance) {
            accelerate();
            report();
        }
        getWinnersPosition();
    }

    private void accelerate() {
        this.traveled += (int) (Math.random() * MAX_ACCELERATE);
        if (traveled > distance) {this.traveled = distance;}
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void report() {
        synchronized (LOCK) {
            System.out.print(car + " ▸ \uEE03");
            for (int i = 0; i < traveled; i++) {
                System.out.print("\uEE04");
            }
            for (int i = 0; i < (distance - traveled); i++) {
                System.out.print("\uEE01");
            }
            System.out.print("\uEE02\n");
        }
    }

    private void getWinnersPosition() {
        synchronized (LOCK) {
            if (traveled >= distance) {
                position++;
                System.out.print("▐");
                for(int i = 0; i < distance + 5; i++) {
                    System.out.print("▞");
                }
                System.out.print("▋");
                System.out.printf("\n%s finished with #%s position\n", car, position);
            }
        }

    }

}
