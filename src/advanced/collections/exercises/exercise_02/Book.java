package advanced.collections.exercises.exercise_02;

import java.util.Comparator;
import java.util.Objects;

public class Book {
    int id;
    String title;
    String author;
    String category;
    boolean available;

    public Book(
            int id,
            String title,
            String author,
            String category,
            boolean available
    ) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.available = available;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return String.format(
                "BOOK-%s: %s by %s from %s is %s",
                id, title, author, category, (available ? "available" : "unavailable")
        );
    }
}
