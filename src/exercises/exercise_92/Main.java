package exercises.exercise_92;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {

        List<User> users = List.of(
                new User(
                        new Address("NY", "EUA", "Barkley street"),
                        20,
                        "john@email.com",
                        "john"),
                new User(
                        new Address("LA", "EUA", "Mines street"),
                        24,
                        "jane@email.com",
                        "jane"),
                new User(
                        new Address("BO", "EUA", "Nash street"),
                        27,
                        "abby@email.com",
                        "abby")
        );

        String usersJson = toJSONString(users);
        System.out.println("TO STRING JSON: " + usersJson);

        // List<User> usersFromStringJson = fromJSONString(usersJson);
        // System.out.println("FROM STRING JSON: " + usersFromStringJson);

        Path file = Path.of("src", "exercises", "exercise_92", "file.json");
        toJSONFile(users, file.toFile());

        // List<User> usersFromFile = fromJSONFile(file.toFile());
        // usersFromFile.forEach(user -> System.out.println(user.getAddress()));

    }

    public static String toJSONString(List<User> obj) throws JsonProcessingException {
        return JsonUtils.getMapper().writeValueAsString(obj);
    }

    public static List<User> fromJSONString(String json) throws JsonProcessingException {
        return JsonUtils.getMapper().readValue(json, new TypeReference<List<User>>() {});
    }

    public static void toJSONFile(List<User> obj, File file) throws IOException {
        JsonUtils.getMapper().writeValue(file, obj);
    }

    public static List<User> fromJSONFile(File file) throws IOException {
        return JsonUtils.getMapper().readValue(file, new TypeReference<List<User>>() {});
    }

}
