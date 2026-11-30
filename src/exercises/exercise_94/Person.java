package exercises.exercise_94;

public class Person {

    private String name;
    private int age;
    private String email;

    public Person(int age, String email, String name) {
        this.age = age;
        this.email = email;
        this.name = name;
    }

    public Person() {}

    public void setAge(int age) {
        this.age = age;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
