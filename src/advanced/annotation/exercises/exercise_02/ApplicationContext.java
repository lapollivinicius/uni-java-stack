package advanced.annotation.exercises.exercise_02;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;

public class ApplicationContext {

    public boolean execute(Class<?> clazz) throws Exception {

        Object obj = clazz.getConstructor().newInstance();

        Field[] fields = clazz.getDeclaredFields();

        Arrays
                .stream(fields)
                .filter(field -> field.isAnnotationPresent(Autowired.class))
                .forEach(field -> {
                    field.setAccessible(true);
                    try {
                        field.set(obj, new ArrayList<>());
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });

        Method[] methods = clazz.getDeclaredMethods();

        Arrays
                .stream(methods)
                .filter(method -> method.isAnnotationPresent(PostConstruct.class))
                .filter(method -> method.getParameterCount() <= 0)
                .forEach(method -> {
                    method.setAccessible(true);
                    try {
                        method.invoke(obj);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });

        return true;
    }

}
