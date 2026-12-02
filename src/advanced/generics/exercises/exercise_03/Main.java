package advanced.generics.exercises.exercise_03;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>(List.of("john", "jane", "jorge", "miraculous"));

        List<String> processedNames = Processing.process(names, String::toUpperCase);

        System.out.println(processedNames);

    }



}
