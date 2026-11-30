package advanced.reflection;

import java.lang.reflect.*;
import java.util.Arrays;
import java.util.List;

public class Reflection {

    public static void main(String[] args) throws Exception {

        // we use .class to get a ref to our class
        Class<Cat> cat = Cat.class;

        // we can get the ref to "Class" from object using getClass
        Class<? extends String> fromObjectString = "string".getClass();
        System.out.println(fromObjectString);

        // this class "Class" have a lot of method that is used to get, set or modify the class structure in runtime
        String nameClass = cat.getName();
        System.out.println(nameClass);

        Method[] methods = cat.getDeclaredMethods();
        List.of(methods).forEach(System.out::println);

        // reflection allow to create a class by name, strings
        // Cat cat2 = (Cat) Factory.getInstance("advanced.reflection.Cat");
        // cat2.speak();

        // we can interact with class using reflection
        // we need to get the method, constructor or attribute and run
        // constructor(Class.class...)
        Constructor<Cat> catConstructor = cat.getConstructor(String.class, String.class);
        Cat cat2 = catConstructor.newInstance("John", "Doe");
        cat2.speak();
        System.out.println(cat2);

        // with method, we use invoke(Object)
        Class<Dog> dogClass = Dog.class;
        Dog dog = dogClass.getConstructor().newInstance();
        dogClass.getMethod("speak").invoke(dog);

        // working with annotation an apply some logic
        Class<Cat> catClass = Cat.class;
        Arrays
                .stream(catClass.getDeclaredMethods())
                .forEach(method -> {
                    if (method.getAnnotation(ReflectionAnnotation.class) != null) {
                        try {
                            // this method change method visibility
                            method.setAccessible(true);
                            method.invoke(cat2);
                        } catch(IllegalAccessException | InvocationTargetException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                });

        // we can modify class structure, modifying attributes (fields)
        System.out.println(cat2);
        Arrays
                .stream(catClass.getDeclaredFields())
                .forEach(field -> {
                    try {
                        if (field.getName().equals("name")) {
                            field.set(cat2, "Cloe");
                        } else if (field.getName().equals("surname")) {
                            field.set(cat2, "Bridgeton");
                        }
                    } catch ( IllegalArgumentException |  IllegalAccessException e) {
                        throw new RuntimeException(e.getMessage());
                    }
                });
        System.out.println(cat2);

        // we can recover some information from attributes
        for (Field f : catClass.getDeclaredFields()) {
            System.out.println("name: " + f.getName());
            System.out.println("type: " + f.getType().getName());
            System.out.println("isPublic: " + Modifier.isPublic(f.getModifiers()));
            System.out.println("value: " + f.get(cat2));
        }


    }

}
