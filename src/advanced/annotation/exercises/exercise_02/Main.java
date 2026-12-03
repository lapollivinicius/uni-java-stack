package advanced.annotation.exercises.exercise_02;

public class Main {

    public static void main(String[] args) throws Exception {

        ApplicationContext ac = new ApplicationContext();

        var classes = ac.execute(UserRepository.class);
        System.out.println(classes);

    }

}
