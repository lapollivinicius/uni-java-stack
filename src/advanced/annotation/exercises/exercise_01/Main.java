package advanced.annotation.exercises.exercise_01;

import java.util.List;

public class Main {

    public static void main(String[] args) throws IllegalAccessException {

        User user = new User("john@email.com", "@#$11111aA");

        List<String> errors = Validator.validate(user);

        if (!errors.isEmpty()) {
            errors.forEach(System.out::println);
        }

    }

}
