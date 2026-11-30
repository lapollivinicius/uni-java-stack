package exercises.exercise_96;

import exercises.exercise_94.Person;

public class Main {

    public static void main(String[] args) throws Exception {
        Person person = Factory.create(Person.class);
        Factory.modifyFieldValue(person, "name", "john");
        Factory.modifyFieldValue(person, "age", 25);
        Factory.modifyFieldValue(person, "email", "john@email.com");
        Factory.invokeMethod(person, "getAge");
        System.out.println(Factory.fieldsToString(person));
    }

}
