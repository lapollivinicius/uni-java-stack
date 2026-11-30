package exercises.exercise_91;

import java.io.Serializable;

public enum ApplicationCategory implements Serializable {

    SMARTPHONE("Smartphone"),
    TELEVISION("Television"),
    TABLET("Tablet"),
    NOTEBOOK("Notebook"),
    COMPUTER("Computer");

    ApplicationCategory(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    private final String name;

}
