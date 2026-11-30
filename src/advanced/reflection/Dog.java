package advanced.reflection;

public class Dog implements Animal {

    @Override
    public void aMethod() {
        System.out.println("MEOW - ANNOTATION");
    }

    @Override
    public void speak() {
        System.out.println("WOOF");
    }
}
