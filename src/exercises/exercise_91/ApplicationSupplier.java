package exercises.exercise_91;

import java.io.Serializable;

public class ApplicationSupplier implements Serializable {

    String name;
    String contact;
    String website;

    public ApplicationSupplier(String name, String contact, String website) {
        this.name = name;
        this.contact = contact;
        this.website = website;
    }

    @Override
    public String toString() {
        return "ApplicationSupplier{" +
                "contact='" + contact + '\'' +
                ", name='" + name + '\'' +
                ", website='" + website + '\'' +
                '}';
    }
}
