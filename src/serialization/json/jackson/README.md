# Jackson API

## What is it?

Jackson is a Java library mainly used to convert Java objects into JSON and JSON into Java objects.

- **Serialization:** Java object → JSON.
- **Deserialization:** JSON → Java object.

It is widely used in REST applications and Spring Boot to handle data sent and received by APIs.

## installation

**1. Maven (pom.xml)**

Add the following dependency:

```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.20.1</version>
</dependency>
```

**2. Manual JAR installation**

Download the JAR files from Maven Repository and add them to the project classpath.

The following dependencies are also required:
- jackson-core
- jackson-annotations

## ObjectMapper

The main class in Jackson is `ObjectMapper`. It is responsible for converting Java objects to JSON and vice versa.

```java
ObjectMapper mapper = new ObjectMapper();
```

## Serialization (Java → JSON)

We use `writeValueAsString()` to convert an object into a JSON String.

```java
User user = new User("John", 25);

String json = mapper.writeValueAsString(user);

System.out.println(json);
```

Result:

```json
{
    "name": "John",
    "age": 25
}
```

We can also save the object directly into a file:

```java
mapper.writeValue(new File("user.json"), user);
```

## Deserialization (JSON → Java)

We use `readValue()` to convert JSON into a Java object.

```java
String json = """
    {
        "name": "John",
        "age": 25
    }
    """;

User user = mapper.readValue(json, User.class);
```

We can also read directly from a file:

```java
User user = mapper.readValue(
    new File("user.json"),
    User.class
);
```

## Working with Lists

To convert JSON into a list of objects, we can use `TypeReference`.

```java
List<User> users = mapper.readValue(
    json,
    new TypeReference<List<User>>() {}
);
```

This is necessary because Java does not retain all generic type information at runtime (type erasure).

## Common Annotations

Jackson provides annotations to control how objects are converted.

| Annotation          | Purpose                                         |
|---------------------|-------------------------------------------------|
| `@JsonProperty`     | Defines the property name in JSON.              |
| `@JsonIgnore`       | Ignores a property during conversion.           |
| `@JsonFormat`       | Defines the format of dates and other values.   |
| `@JsonInclude`      | Controls which properties are included in JSON. |

Example:

```java
public class User {

    @JsonProperty("user_name")
    private String name;

    @JsonIgnore
    private String password;
}
```

## Custom Serialization and Deserialization

Jackson allows us to customize how Java objects are converted to JSON and vice versa.

### Custom Serialization

We can use `@JsonProperty`, `@JsonIgnore` and other annotations to control how properties appear in JSON.

For more complex cases, we can create a custom serializer by extending `JsonSerializer<T>`.

```java
public class PersonSerializer extends JsonSerializer<Person> {

    @Override
    public void serialize(
        Person person,
        JsonGenerator gen,
        SerializerProvider serializers
    ) throws IOException {

        gen.writeStartObject();
        gen.writeStringField("full_name", person.getName());
        gen.writeNumberField("age", person.getAge());
        gen.writeEndObject();
    }
}
```

To use it, we annotate the class or property with `@JsonSerialize`.

```java
@JsonSerialize(using = PersonSerializer.class)
public class Person {
    // Attributes and methods
}
```

### Custom Deserialization

We can also customize how JSON data is converted into Java objects.

For this, we extend `JsonDeserializer<T>` and override the `deserialize()` method.

```java
public class PersonDeserializer extends JsonDeserializer<Person> {

    @Override
    public Person deserialize(
        JsonParser parser,
        DeserializationContext context
    ) throws IOException {

        JsonNode node = parser.getCodec().readTree(parser);

        String name = node.get("full_name").asText();
        int age = node.get("age").asInt();

        return new Person(name, age);
    }
}
```

To use it, we annotate the class with `@JsonDeserialize`.

```java
@JsonDeserialize(using = PersonDeserializer.class)
public class Person {
    // Attributes and methods
}
```

### Common Annotations

| Annotation         | Purpose                                   |
|--------------------|-------------------------------------------|
| `@JsonSerialize`   | Defines a custom serializer.              |
| `@JsonDeserialize` | Defines a custom deserializer.            |
| `@JsonProperty`    | Defines or maps a JSON property name.     |
| `@JsonIgnore`      | Excludes a property from JSON processing. |

### Summary

- Custom serialization controls how Java objects are converted into JSON.
- Custom deserialization controls how JSON is converted into Java objects.
- `JsonSerializer<T>` is used to implement custom serialization.
- `JsonDeserializer<T>` is used to implement custom deserialization.
- `@JsonSerialize` and `@JsonDeserialize` connect custom implementations to classes or properties.

Custom implementations are useful when the default Jackson behavior is not enough, 
such as when changing data formats, mapping different property names or handling special conversion rules.