package exercises.exercise_99;

import java.text.DateFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class Main {

    public static void main(String[] args) {

        Locale locale = Locale.of("fr", "FR");

        List<Product> products = List.of(
                new Product(LocalDate.of(2026, 10, 26), "apple", 2.49),
                new Product(LocalDate.of(2022, 2, 15), "banana", 4.56),
                new Product(LocalDate.of(2025, 5, 4), "orange", 3.78),
                new Product(LocalDate.of(2023, 11, 22), "pineapple", 10.23),
                new Product(LocalDate.of(2024, 7, 16), "strawberry", 11.45)
        );

        formatProductList(products, locale);

    }

    public static void formatProductList(List<Product> products, Locale locale) {
        StringBuilder string = new StringBuilder();
        ResourceBundle bundle = ResourceBundle.getBundle("exercises.exercise_99.Items", locale);
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(locale);
        DateTimeFormatter dataFormat = DateTimeFormatter.ofPattern("dd/MM/yy");

        string.append("| NAME        | PRICE       |DATE         |\n");
        string.append("|-------------|-------------|-------------|\n");
        products.forEach(product -> {
            string.append(
                    String.format("| %-12s| %-12s| %-12s|\n",
                            bundle.getString(product.nameKey),
                            currencyFormat.format(product.price),
                            product.datePurchase.format(dataFormat)
                    )
            );
        });

        System.out.println(string);
    }

}
