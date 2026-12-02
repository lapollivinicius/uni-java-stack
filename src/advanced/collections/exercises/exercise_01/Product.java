package advanced.collections.exercises.exercise_01;

public class Product {

    int id;
    String title;
    double price;
    int stock;
    Category category;

    public Product(Category category, int id, double price, int stock, String title) {
        this.category = category;
        this.id = id;
        this.price = price;
        this.stock = stock;
        this.title = title;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                ", category=" + category +
                '}';
    }
}
