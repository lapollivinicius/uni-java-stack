package advanced.serialization.json.jackson;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.Arrays;

public class Person {

    // this annotations will rename the attribute, this new name is used to set and get from json
    @JsonProperty("person_name")
    private String name;
    private int age;
    private double height;

    // this annotations make this attribute ignored
    @JsonIgnore
    private String[] pets;

    // this annotation is used to format date time to json, get or set from json
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    private LocalDate birthdate;

    public Person(
            int age,
            double height,
            String name,
            String[] pets,
            LocalDate birthdate
    ) {
        this.age = age;
        this.height = height;
        this.name = name;
        this.pets = pets;
        this.birthdate = birthdate;
    }

    public Person() {}

    public int getAge() {
        return age;
    }

    public double getHeight() {
        return height;
    }

    public String getName() {
        return name;
    }

    public String[] getPets() {
        return pets;
    }

    public LocalDate getBirthdate() {return birthdate;}

    public void setAge(int age) {this.age = age;}

    public void setHeight(double height) {this.height = height;}

    public void setName(String name) {this.name = name;}

    public void setPets(String[] pets) {this.pets = pets;}

    public void setBirthdate(LocalDate birthdate) {this.birthdate = birthdate;}

    @Override
    public String toString() {
        return "Person{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", height=" + height +
                ", pets=" + Arrays.toString(pets) +
                ", birthdate=" + birthdate +
                '}';
    }
}
