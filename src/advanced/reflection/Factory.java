package advanced.reflection;

import java.lang.reflect.Constructor;

public class Factory {

    public static Object getInstance(String name) throws Exception {

        // forName search for a class with the same name and return an ref to class
        Class<?> _class = Class.forName(name);
        Constructor<?> constructor = _class.getConstructor();
        return constructor.newInstance();
    }

}
