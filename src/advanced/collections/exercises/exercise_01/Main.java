package advanced.collections.exercises.exercise_01;

public class Main {

    public static void main(String[] args) {

        Product product = new Product(
                Category.SMARTPHONE,
                123,
                100.00,
                10,
                "Iphone"
        );

        Stock stock = new Stock();

        stock.registerProduct(product);

        System.out.println(stock.findAll());

    }

}
