package advanced.i18n;

import java.util.ListResourceBundle;

// this is other way to getting resource, but from an object
// this class Message working like .properties and it will consider in search for resources
public class Messages_en_US extends ListResourceBundle {

    @Override
    protected Object[][] getContents() {
        return new Object[][] {
                {"msg", "hello from EUA"},
                {"greetings", "hi from EUA"},
                {"sentence", "this {0, number} products costs {0, number,currency}"}
        };
    }
}
