package advanced.collections.exercises.exercise_02;

import exercises.exercise_92.User;

import java.util.*;
import java.util.stream.Collectors;

public class Library {

    Set<Book> books = new HashSet<>();

    public boolean registerBook(Book book) {
        return books.add(book);
    }

    public List<Book> findAll() {
        return List.copyOf(books);
    }

    public Set<String> getAuthors() {
        return books
                .stream()
                .map(book -> book.author)
                .collect(Collectors.toSet());
    }

    public Optional<Book> findBookById(int id) {
        return books
                .stream()
                .filter(book -> book.id == id)
                .findFirst();
    }

    public boolean removeById(int id) {
        return books.removeIf(book -> book.id == id);
    }

    public Map<String, List<Book>> listBooksByCategory() {
        return books
                .stream()
                .collect(Collectors.groupingBy(book -> book.category));
    }

    public List<Book> getAllSorted() {
        List<Book> list = new ArrayList<>(this.findAll());
        list.sort(Comparator.comparing((Book b) -> b.title).thenComparing((Book b) -> b.author));
        return list;
    }

    public List<Book> getAvailableBooks() {
        return books
                .stream()
                .filter(book -> book.available)
                .toList();
    }



}
