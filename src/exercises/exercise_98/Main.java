package exercises.exercise_98;

public class Main {

    public static void main(String[] args) throws Exception {

        User user = new User(12345L, "john", "john@email.com", 20);

        ObjectInspector.changeField(user, "name", "abby");

        System.out.println(user);

    }

}
