package exercises.exercise_98;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

public class ObjectInspector {

    public static <T> void inspectClass(T obj) {
        Class<?> clazz = obj.getClass();
        System.out.println("FULLNAME: " + clazz.getName());
        System.out.println("NAME: " + clazz.getSimpleName());
        System.out.println("SUPER: " + clazz.getSuperclass());
        System.out.println("INTERFACES: " + Arrays.toString(clazz.getInterfaces()));
    }

    public static <T> void inspectFields(T obj) {
        Class<?> clazz = obj.getClass();
        Arrays
                .stream(clazz.getDeclaredFields())
                .forEach(field -> {
                    field.setAccessible(true);
                    System.out.print(" " + List.of(field.getType().toString().split("\\.")).getLast() + " ");
                    System.out.print(field.getName());
                    try {
                        System.out.print(" = " + field.get(obj) + "\n");
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                });
    }

    public static <T> void inspectMethods(T obj) {
        Class<?> clazz = obj.getClass();
        Arrays
                .stream(clazz.getDeclaredMethods())
                .forEach(method -> {
                    System.out.println("NAME: " + method.getName());
                    System.out.println("RETURN TYPE: " + method.getReturnType());
                    System.out.println("PARAMS: " + Arrays.toString(method.getParameters()));
                    System.out.println("MODS: " + Modifier.toString(method.getModifiers()));
                    System.out.println("-------------------");
                });
    }

    public static <T, U> void changeField(T obj, String field, U value) throws Exception {
        Class<?> clazz = obj.getClass();
        Field currentField = clazz.getDeclaredField(field);
        currentField.setAccessible(true);
        currentField.set(obj, value);
    }

    public static <T> void invokeMethod(T obj, String methodName) throws Exception {
        Class<?> clazz = obj.getClass();
            Method method = clazz.getDeclaredMethod(methodName);
            if (method.getParameterCount() != 0) throw new NoSuchElementException();
            method.setAccessible(true);
            System.out.printf(
                    "%s with return type %s results '%s' \n",
                    method.getName(),
                    List.of(method.getReturnType().toString().split("\\.")).getLast(),
                    method.invoke(obj));
    }

    public <T> void printObject(T obj) throws Exception {
        Class<?> clazz = obj.getClass();
        StringBuilder result = new StringBuilder();
        result.append(clazz.getSimpleName()).append("{ \n");
        for (Field f : clazz.getDeclaredFields()) {
            result
                    .append("    ")
                    .append(f.getName())
                    .append(": ")
                    .append(f.get(obj))
                    .append("\n");
        }
        result.append("}");
        System.out.println(result);
    }
}
