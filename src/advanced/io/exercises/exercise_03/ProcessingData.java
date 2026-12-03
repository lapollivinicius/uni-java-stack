package advanced.io.exercises.exercise_03;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

class ProcessingData {

    protected final Path DATA_ROOT = Path.of("src", "advanced", "io", "exercises", "exercise_03", "data");

    public void getContent() throws IOException {
        List<Path> paths = new ArrayList<>();
        try (var list = Files.list(DATA_ROOT.resolve("input"))) {
            paths.add(list.toList());
        }

        BufferedReader reader = new BufferedReader(new FileReader(paths.getFirst().toFile()));
        System.out.println(reader.readLine());

    }


}
