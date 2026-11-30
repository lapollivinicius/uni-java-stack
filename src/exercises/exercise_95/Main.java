package exercises.exercise_95;

import exercises.exercise_94.Person;
import java.lang.reflect.Field;

public class Main {

    public static void main(String[] args) throws Exception {
        Person person = new Person(20, null, "john");

        System.out.println(inString(person));
    }

    public static <T> String inString(T obj) throws Exception {
        if (obj == null) return null;
        Class<?> clazz = obj.getClass();

        StringBuilder result = new StringBuilder();

        result.append(String.format("Class: %s \n", clazz.getSimpleName()));

        Field[] fields = clazz.getDeclaredFields();

        for (Field f : fields) {
            f.setAccessible(true);
            result.append(
                    String.format(
                            "%s = %s\n",
                            f.getName(),
                            f.get(obj)
                    )
            );
        }

        return result.toString();
    }

}
