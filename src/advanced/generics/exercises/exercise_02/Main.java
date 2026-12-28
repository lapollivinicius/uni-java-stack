package advanced.generics.exercises.exercise_02;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {


    public static void main(String[] args) {

        // List<String> readAll = new ArrayList<>(List.of("john", "mary", "anne", "belle", "jane"));
        // List<Integer> readAll = new ArrayList<>(List.of(6,1,2,7,3,9,8,4,5));
        // List<Double> readAll = new ArrayList<>(List.of(1.1,3.3,5.5,2.2,7.7,4.4,8.8,9.9,6.6));

        List<Employee> list = new ArrayList<>(List.of(
                new Employee("john", "doe", 20, 1.70, 93),
                new Employee("mary", "river", 23, 1.74, 57),
                new Employee("jane", "buster", 24, 1.66, 79),
                new Employee("abby", "clinton", 27, 1.80, 43)
        ));

        Ranking<Employee> rank = new Ranking<>();
        System.out.println(rank.max(list));
        System.out.println(rank.min(list));
        System.out.println(rank.sort(list));
        System.out.println(rank.getSome(list, 2));


    }

    record Employee(
            String name,
            String surname,
            int age,
            double height,
            int points
    ) implements Comparable<Employee> {
        @Override
        public int compareTo(Employee o) {
            return Double.compare(this.points(), o.points());
        }
    }

}
