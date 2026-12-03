package advanced.annotation.exercises.exercise_01;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {

    public static <T> List<String> validate(T obj) throws IllegalAccessException {

        Class<?> clazz = obj.getClass();

        Field[] fields = clazz.getDeclaredFields();

        List<String> errors = new ArrayList<>();
        Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9-]+(\\.[a-zA-Z0-9-]+)*\\.[a-zA-Z]{2,}$");;
        Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*@)(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])[@#$0-9a-zA-Z]{6,}$");

        for (Field field : fields) {
            field.setAccessible(true);
            Object currentValue = field.get(obj);

            if (field.isAnnotationPresent(NotNull.class)) {
                if (currentValue == null) throw new NullPointerException();
            }

            if (field.isAnnotationPresent(Email.class)) {
                Matcher matcher = EMAIL_PATTERN.matcher((String) currentValue);
                if (!matcher.matches()) {
                    errors.add("Invalid Email");
                }
            }

            if (field.isAnnotationPresent(Password.class)) { //
                Matcher matcher = PASSWORD_PATTERN.matcher((String) currentValue);
                if (!matcher.matches()) {
                    errors.add("Invalid password");
                }
            }

            if (field.isAnnotationPresent(MinLength.class)) {
                int min = field.getAnnotation(MinLength.class).value();
                if (currentValue.toString().length() < min) {
                    errors.add(
                            String.format(
                                    "The field %s must have at least %d character",
                                    field.getName(),
                                    min
                            )
                    );
                }
            }

            if (field.isAnnotationPresent(MaxLength.class)) {
                int max = field.getAnnotation(MaxLength.class).value();
                if (currentValue.toString().length() > max) {
                    errors.add(
                            String.format(
                                    "The field %s don't have more than %d character",
                                    field.getName(),
                                    max
                            )
                    );
                }
            }

        }
        return errors;
    }

}
