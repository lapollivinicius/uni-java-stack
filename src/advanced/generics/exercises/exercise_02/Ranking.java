package advanced.generics.exercises.exercise_02;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Ranking<T extends Comparable<T>> {

    public T max(List<T> list) {
        return list
                .stream()
                .max(Comparator.naturalOrder())
                .stream()
                .findFirst()
                .orElse(null);
    }

    public T min(List<T> list) {
        return list
                .stream()
                .min(Comparator.naturalOrder())
                .stream()
                .findFirst()
                .orElse(null);
    }

    public List<T> sort(List<T> list) {
        List<T> newList = new java.util.ArrayList<>(List.copyOf(list));
        newList.sort(Comparator.reverseOrder());
        return newList;
    }

    public List<T> getSome(List<T> list, int amount) {
        List<T> currentList = this.sort(list);
        List<T> newList = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            newList.add(currentList.get(i));
        }
        return newList;
    }

}
