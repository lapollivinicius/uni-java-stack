package advanced.collections.exercises.exercise_02;

public class Main {

    public static void main(String[] args) {

        Book book1 = new Book(1, "Chronics of Narnia", "CS", "Adventure", true);
        Book book2 = new Book(2, "The little Prince", "Saint-Exupéry", "Adventure", true);
        Book book3 = new Book(3, "Percy Jackson", "Rick", "Fantasy", true);
        Book book4 = new Book(4, "Harry Potter", "JK", "Magic", true);

        Library lib = new Library();

        lib.registerBook(book1);
        lib.registerBook(book2);
        lib.registerBook(book3);
        lib.registerBook(book4);

        lib.getAuthors().forEach(System.out::println);

        // lib.removeById(1);

        lib.listBooksByCategory().forEach((k, v) -> System.out.printf("%s=%s \n", k, v));
        lib.getAllSorted().forEach(System.out::println);

    }

}
