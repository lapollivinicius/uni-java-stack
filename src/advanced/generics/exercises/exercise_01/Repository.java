package advanced.generics.exercises.exercise_01;

import java.util.ArrayList;
import java.util.List;

public class Repository<T> {

    private final List<T> database = new ArrayList<>();

    public void save(T entity) {
        database.add(entity);
    }

    public List<T> findAll() {
        return database;
    }

    public T findByIndex(int index) {
        return database.get(index);
    }

    public void delete(T entity) {
        database.remove(entity);
    }

    public int count() {
        return database.size();
    }

}
