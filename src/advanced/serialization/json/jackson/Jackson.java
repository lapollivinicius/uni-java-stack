package advanced.serialization.json.jackson;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Map;

public class Jackson {

    public static void main(String[] args) throws IOException {

        Person person = new Person(
                20,
                1.89,
                null,
                new String[]{"nina", "cloe", "mars"},
                LocalDate.of(2000, 1,1)
        );

        // we use the mapper to map our objects to convert in json
        // jackson use getters to get the attributes**
        ObjectMapper mapper = new ObjectMapper();

        // we need to register JavaTimeModule to mapper handle with date correctly
        mapper.registerModule(new JavaTimeModule());

        // jackson always will put json in a line, but we can define an indentation
        // or can use by call with writerWithDefaultPrettyPrinter()
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        // we can exclude null fields with jackson
        mapper.setDefaultPropertyInclusion(JsonInclude.Include.NON_NULL);

        // we can also define a visibility to fields
        mapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);

        // this method convert object in a string json
        String json = mapper.writeValueAsString(person);
        System.out.println(json);

        Path file = Path.of("src", "advanced/serialization", "json", "jackson", "file.json");
        try (OutputStream out = Files.newOutputStream(file)) {

            // this method can write the json string in a file
            mapper.writeValue(out, person);
        }

        String personJson = """
                {
                    "person_name": null,
                    "age": 20,
                    "height": 1.77,
                    "pets": ["nina", "cloe", "pete"],
                    "birthdate": "10/10/2000"
                }
                """;

        // to convert a json in an object we can use a method to read this
        // it needs a constructor to instance the class
        Person personFromJson = mapper.readValue(personJson, Person.class);

        System.out.println(personFromJson);

        String item = """
                {
                    "max": 10,
                    "min": 1
                }
                """;

        // we can use read to map json in a map
        // to typing usually is used TypeReference (abstract subclass) to define the types
        Map<String, Integer> itemMap = mapper.readValue(
                item,
                // subs -> Map.class and <type> can be omitted
                new TypeReference<Map<String, Integer>>() {}
        );
        System.out.println(itemMap);


        // to read a json from file, we can use a reader, input file as param to mapper
        Person person2;
        try (InputStream in = Files.newInputStream(file)) {

            // this method can write the json string in a file
            person2 = mapper.readValue(in, Person.class);
        }
        System.out.println(person2);

        // customized deserializer
        String phone = """
                {
                    "phone": "+55 48 99999-9999"
                }
                """;
        BrazilianPhoneNumber bpn = mapper.readValue(phone, BrazilianPhoneNumber.class);
        System.out.println(bpn);

        // customized serializer
        String phoneJson = mapper.writeValueAsString(bpn);
        System.out.println(phoneJson);

    }

    // this annotations define a serializer to this
    @JsonSerialize(using = Serializer.class)
    // this annotations define a deserializer to this class, allowing customized map
    @JsonDeserialize(using = Deserializer.class)
    public record BrazilianPhoneNumber(String countryCode, String DDD, String phoneNumber) {};

}
