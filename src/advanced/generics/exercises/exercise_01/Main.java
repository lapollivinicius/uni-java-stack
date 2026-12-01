package advanced.generics.exercises.exercise_01;

import src.exercises.exercise_76.User;

public class Main {

    public static void main(String[] args) {

        Repository<User> rp = new Repository<>();

        User user1 = new User("john", 20, "john@gmail.com", true);
        User user2 = new User("mary", 22, "mary@gmail.com", true);

        rp.save(user1);
        rp.save(user2);

        rp.findAll().forEach(System.out::println);
        System.out.println(rp.findByIndex(1).getName());

    }

}
