package advanced.serialization.json.jackson;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

import java.io.IOException;

public class Serializer extends StdSerializer<Jackson.BrazilianPhoneNumber> {

    public Serializer() {this(null);}
    protected Serializer(Class<Jackson.BrazilianPhoneNumber> t) {super(t);}

    @Override
    public void serialize(
            Jackson.BrazilianPhoneNumber brazilianPhoneNumber,
            JsonGenerator generator,
            SerializerProvider provider
    ) throws IOException {
        String phoneNumber = String.format(
                "+%s (%s) %s-%s",
                brazilianPhoneNumber.countryCode(),
                brazilianPhoneNumber.DDD(),
                brazilianPhoneNumber.phoneNumber().substring(0, 5),
                brazilianPhoneNumber.phoneNumber().substring(5)
                );

        generator.writeStartObject();
        generator.writeStringField("phone", phoneNumber);
        generator.writeEndObject();
    }
}
