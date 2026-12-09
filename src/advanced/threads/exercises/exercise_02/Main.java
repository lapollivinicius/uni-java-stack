package advanced.threads.exercises.exercise_02;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        BankAccount bankAccount = new BankAccount(1000.00);

        Runnable p1 = () -> {
            try {
                // bankAccount.deposit(500);
                System.out.println("1");
                throw new InterruptedException();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Runnable p2 = () -> {
            try {
                System.out.println("2");
                bankAccount.withdraw(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Runnable p3 = () -> {
            try {
                System.out.println("3");
                bankAccount.deposit(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Thread t1 = new Thread(p1);
        Thread t2 = new Thread(p2);
        Thread t3 = new Thread(p3);

        t3.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
        t3.start();

        System.out.println("state: " + t1.getState());
        System.out.println("is thread alive? " + t1.isAlive());
        System.out.println("was thread interrupted? " + t1.isInterrupted());
        System.out.println("is thread a deamon? " + t1.isDaemon());

        t1.join();
        t2.join();
        t3.join();

        System.out.println(bankAccount.getBalance());

    }

}
