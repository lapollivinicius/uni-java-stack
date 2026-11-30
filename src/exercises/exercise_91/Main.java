package exercises.exercise_91;

import exercises.exercise_90.ApplicationUser;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException, ClassNotFoundException {

        ApplicationSupplier supplier = new ApplicationSupplier(
                "PHONES-FIRM",
                "555-112",
                "www.phones-firm.com"
        );

        ApplicationProduct product = new ApplicationProduct(
                ApplicationCategory.SMARTPHONE,
                "Iphone XX",
                2000.00,
                10,
                supplier
        );

        Path file = Path.of( "src", "exercises", "exercise_91", "bin").resolve("product.bin");

        // ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(file));
        // oos.writeObject(product);
        // oos.close();

         ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(file));
         ApplicationProduct _product = (ApplicationProduct) ois.readObject();
         ois.close();
         System.out.println(_product.supplier.name);

    }

}
