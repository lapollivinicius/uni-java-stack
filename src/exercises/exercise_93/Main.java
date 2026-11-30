package exercises.exercise_93;

import com.fasterxml.jackson.core.type.TypeReference;
import exercises.exercise_92.JsonUtils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws IOException {

        Shapes shapes = new Shapes();

        Circle circle = new Circle(
                Integer.parseInt(
                        shapes.getProperties(ShapeTypes.CIRCLE)
                                .properties()
                                .get("radius")
                )
        );
        Square square = new Square(
                Integer.parseInt(
                        shapes.getProperties(ShapeTypes.SQUARE)
                                .properties()
                                .get("size")
                )
        );
        Rectangle rectangle = new Rectangle(
                Double.parseDouble(
                        shapes.getProperties(ShapeTypes.RECTANGLE)
                                .properties()
                                .get("width")
                ),
                Double.parseDouble(
                        shapes.getProperties(ShapeTypes.RECTANGLE)
                                .properties()
                                .get("height")
                )
        );

        System.out.println(circle + "\n" + square + "\n" + rectangle);
    }

    public enum ShapeTypes { RECTANGLE, CIRCLE, SQUARE }

    public record Circle(int radius) {};
    public record Square(int size) {};
    public record Rectangle(double width, double height) {};

    public record Shape(ShapeTypes type, Map<String, String> properties) {};

    public static class Shapes {

        private final List<Shape> shapes;

        public Shapes() throws IOException {
            Path file = Path.of("src", "exercises", "exercise_93", "file.json");
            this.shapes = JsonUtils.getMapper().readValue(file.toFile(), new TypeReference<>() {});
        }

        public Shape getProperties(ShapeTypes type) {
            return shapes
                    .stream()
                    .filter( shape -> shape.type.equals(type))
                    .findFirst()
                    .orElseThrow();
        }
    }
}
