package exercises.exercise_92;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

import java.io.IOException;

public class AddressSerializate extends StdSerializer<Address> {
    
    public AddressSerializate() {this(null);}
    
    protected AddressSerializate(Class<Address> t) {super(t);}

    @Override
    public void serialize(Address address, JsonGenerator generator, SerializerProvider provider) throws IOException {

        String fullAddress = String.format(
                "%s, %s - %s",
                address.getStreet(),
                address.getCity(),
                address.getCountry()
        );

        generator.writeString(fullAddress);
    }
}
