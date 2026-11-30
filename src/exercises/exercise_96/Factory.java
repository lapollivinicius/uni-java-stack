package exercises.exercise_96;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.NoSuchElementException;

@SuppressWarnings("unchecked")
public class Factory {

    public static <T> T create(Class<T> ref) throws Exception {
        Constructor<T> constructor = ref.getConstructor();
        return constructor.newInstance();
    }

    public static <T> Method[] retrievePrivateMethods(Class<T> ref) {
        return (Method[]) Arrays
                .stream(ref.getDeclaredMethods())
                .filter(m -> Modifier.isPrivate(m.getModifiers()))
                .toArray();
    }

    public static <T, U> void modifyFieldValue(T obj, String field, U value) throws Exception {
        if (obj == null || field == null) return;
        Class<T> clazz = (Class<T>) obj.getClass();
        Field currentField = clazz.getDeclaredField(field);
        currentField.setAccessible(true);
        currentField.set(obj, value);
    }

    public static <T> String fieldsToString(T obj) throws Exception {
        Class<T> clazz = (Class<T>) obj.getClass();
        StringBuilder result = new StringBuilder();
        result.append("FIELDS: ");
        for (Field f : clazz.getDeclaredFields()) {
            f.setAccessible(true);
            result.append(
                    String.format(
                            "%s = %s | ",
                            f.getName(),
                            f.get(obj)
                    )
            );
        }
        return result.toString();
    }

    public static <T> void invokeMethod(T obj, String methodName) {
        Class<T> clazz = (Class<T>) obj.getClass();
        try {
            Method method = clazz.getDeclaredMethod(methodName);
            if (method.getParameterCount() != 0) throw new NoSuchElementException();
            method.setAccessible(true);
            System.out.printf("%s with return type %s results %s \n", method.getName(), method.getReturnType(), method.invoke(obj));
        } catch (Exception e) {
            System.out.println("method not found");
            return;
        }
    }

}
