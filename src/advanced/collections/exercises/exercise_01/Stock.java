package advanced.collections.exercises.exercise_01;

import java.util.*;

public class Stock {

    List<Product> products = new ArrayList<>();
    Set<Category> categories = new HashSet<>();

    public void registerProduct(Product product) {
        if (this.findById(product.id).isPresent()) {
            throw new IllegalArgumentException("already id exists");
        }
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public Optional<Product> findById(int id) {
        return products
                .stream()
                .filter(product -> product.id == id)
                .findFirst();
    }

    public List<Product> findAll() {
        return products;
    }

}
