package exercises.exercise_92;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public class User {

    private String name;

    @JsonIgnore
    private int age;

    @JsonProperty("user_email")
    private String email;
    private Address address;

    public User() {}

    public User(Address address, int age, String email, String name) {
        this.address = address;
        this.age = age;
        this.email = email;
        this.name = name;
    }

    public Address getAddress() {return address;}

    public void setAddress(Address address) {this.address = address;}

    public int getAge() {return age;}

    public void setAge(int age) {this.age = age;}

    public String getEmail() {return email;}

    public void setEmail(String email) {this.email = email;}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    @Override
    public String toString() {
        return "User{" +
                "address=" + address +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                '}';
    }
}
