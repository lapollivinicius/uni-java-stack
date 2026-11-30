package exercises.exercise_91;

import java.io.Serializable;

public class ApplicationProduct implements Serializable {

    String name;
    double price;
    int quantity;
    ApplicationCategory category;
    ApplicationSupplier supplier;

    public ApplicationProduct(
            ApplicationCategory category,
            String name,
            double price,
            int quantity,
            ApplicationSupplier supplier
    ) {
        this.category = category;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.supplier = supplier;
    }

    @Override
    public String toString() {
        return "ApplicationProduct{" +
                "category=" + category +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", supplier=" + supplier +
                '}';
    }
}
