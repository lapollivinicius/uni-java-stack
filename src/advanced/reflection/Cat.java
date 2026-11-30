package advanced.reflection;

public class Cat implements Animal {

    String name;
    String surname;

    public Cat(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    @ReflectionAnnotation
    @Override
    public void aMethod() {
        System.out.println("MEOW - ANNOTATION");
    }

    @Override
    public void speak() {
        System.out.println("MEOW");
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }
}
