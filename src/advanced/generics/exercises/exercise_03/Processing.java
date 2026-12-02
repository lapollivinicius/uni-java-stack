package advanced.generics.exercises.exercise_03;

import java.util.List;

@SuppressWarnings("unchecked")
public class Processing {

    public static <T, R> List<R> process(
            List<T> obj,
            Processor<? super T, ? extends R> processor
    ) {
        return (List<R>) obj
                .stream()
                .map(processor::run)
                .toList();
    }

}
