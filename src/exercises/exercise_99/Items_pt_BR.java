package exercises.exercise_99;

import java.util.ListResourceBundle;

public class Items_pt_BR extends ListResourceBundle {
    @Override
    protected Object[][] getContents() {
        return new Object[][] {
                {"apple", "maçã"},
                {"banana", "banana"},
                {"orange", "laranja"},
                {"pineapple", "abacaxi"},
                {"strawberry", "morango"}
        };
    }
}
