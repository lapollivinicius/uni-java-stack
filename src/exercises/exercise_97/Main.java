package exercises.exercise_97;

import advanced.reflection.ReflectionAnnotation;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Arrays
                .stream(Calculate.class.getDeclaredMethods())
                .forEach(method -> {
                    if (method.getAnnotation(CalculateWithTax.class) != null) {
                        method.setAccessible(true);
                        try {
                            var value = method.getAnnotation(CalculateWithTax.class).value();
                            System.out.printf("%s = %s \n", method.getName(), method.invoke(null, (10 * value)));
                        } catch(IllegalAccessException | InvocationTargetException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                });
    }



}
