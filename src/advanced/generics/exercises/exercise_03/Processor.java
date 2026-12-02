package advanced.generics.exercises.exercise_03;

@FunctionalInterface
public interface Processor<T, R> {
    R run(T obj);
}
