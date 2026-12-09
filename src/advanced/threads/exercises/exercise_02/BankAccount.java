package advanced.threads.exercises.exercise_02;

public class BankAccount {

    private final Object LOCK = new Object();
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) throws InterruptedException {
        Thread.sleep(300);

        synchronized (LOCK) {
            if (amount <= 0) return;
            this.balance += amount;
        }
    }

    public void withdraw(double amount) throws InterruptedException {
        Thread.sleep(300);
        synchronized (LOCK) {
            if (amount > this.balance || amount <= 0) return;
            this.balance -= amount;
        }
    }

    public double getBalance() {
        synchronized (LOCK) {
            return this.balance;
        }
    }
}
