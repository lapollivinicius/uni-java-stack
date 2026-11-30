package exercises.exercise_99;

import java.time.LocalDate;

public class Product {

    String nameKey;
    double price;
    LocalDate datePurchase;

    public Product(LocalDate datePurchase, String nameKey, double price) {
        this.datePurchase = datePurchase;
        this.nameKey = nameKey;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "datePurchase=" + datePurchase +
                ", name='" + nameKey + '\'' +
                ", price=" + price +
                '}';
    }
}
