package advanced.threads.exercises.exercise_01;

public class Order {

    private int id;
    private String customer;
    private double total;
    private Status status;

    public Order(int id, String customer, double total, Status status) {
        this.id = id;
        this.customer = customer;
        this.total = total;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("Order #%d %s total: $%f.2 -> %s", id, customer, total, status);
    }
}

