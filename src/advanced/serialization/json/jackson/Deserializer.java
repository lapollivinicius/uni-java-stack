package advanced.serialization.json.jackson;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;

import java.io.IOException;

// when we have a json that need a special map, we have to create a customized deserializer
// this deserializer will mapper some date and return a class with correctly attributes
// needs extends StdDeserializer
public class Deserializer extends StdDeserializer<Jackson.BrazilianPhoneNumber> {

    public Deserializer() {this(null);}
    protected Deserializer(Class<?> vc) {super(vc);}

    @Override
    public Jackson.BrazilianPhoneNumber deserialize(
            JsonParser parser,
            DeserializationContext context
    ) throws IOException, JacksonException {

        // encode the json and parse in a node (similar to dom)
        JsonNode node = parser.getCodec().readTree(parser);

        // get the field as String
        String fullPhoneNumber = node.get("phone").asText();

        String rawPhoneNumber = fullPhoneNumber.replaceAll("[\\s-+]", "");

        // map data in a class
        return new Jackson.BrazilianPhoneNumber(
                rawPhoneNumber.substring(0, 2),
                rawPhoneNumber.substring(2, 4),
                rawPhoneNumber.substring(4)
                );
    }
}
