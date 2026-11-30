package exercises.exercise_99;

import java.util.ListResourceBundle;

public class Items extends ListResourceBundle {
    @Override
    protected Object[][] getContents() {
        return new Object[][] {
                {"apple", "apple"},
                {"banana", "banana"},
                {"orange", "orange"},
                {"pineapple", "pineapple"},
                {"strawberry", "strawberry"}
        };
    }
}
