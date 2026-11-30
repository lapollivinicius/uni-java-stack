package exercises.exercise_94;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Person person = new Person(20, "john@email.com", "john");
        LocalTime now = LocalTime.now();
        executeGetters(person);

    }
    @SuppressWarnings("unchecked")
    public static <T> void executeGetters(T obj) {
        if (obj == null) return;
        Class<T> clazz = (Class<T>) obj.getClass();
        Arrays
                .stream(clazz.getDeclaredMethods())
                .filter(method -> method.getName().startsWith("get"))
                .filter(method -> method.getParameterCount() == 0)
                .forEach(method -> {
                    method.setAccessible(true);
                    try {
                        System.out.println(method.getName() + "=" + method.invoke(obj));
                    } catch (InvocationTargetException | IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }

                });
    }

}
