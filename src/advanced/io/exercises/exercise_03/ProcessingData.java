package advanced.io.exercises.exercise_03;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

class ProcessingData {

    private final Path SOURCE_DATA = Path.of("src", "advanced", "io", "exercises", "exercise_03", "data");
    private final List<Path> processedLogs = new ArrayList<>();

    private List<Log> getLogs() throws IOException, NullPointerException {
        List<Log> logs = new ArrayList<>();
        try (Stream<Path> paths = Files.list(SOURCE_DATA.resolve("input"))) {
            for (Path path : paths.toList()) {
                processedLogs.add(path);
                String line;
                try (BufferedReader reader = Files.newBufferedReader(path)) {
                    while ((line = reader.readLine()) != null) {
                        if (line.isEmpty()) continue;
                        String[] parts = line.split("\\|");
                        logs.add(new Log(LocalDateTime.parse(parts[0].trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), parts[1].trim(), parts[2].trim()));
                    }
                } catch (IOException e) {
                    throw new IOException(e);
                }
            }
        }
        return logs;
    }

    private String processLogs(List<Log> logs) {
        StringBuilder summary = new StringBuilder();

        Long infoCount = logs
                .stream()
                .filter(log -> log.getType().equals("INFO"))
                .count();
        Long warningCount = logs
                .stream()
                .filter(log -> log.getType().equals("WARNING"))
                .count();
        Long errorCount = logs
                .stream()
                .filter(log -> log.getType().equals("ERROR"))
                .count();

        summary.append(String.format("REGISTERS: %d \n", logs.size()));
        summary.append(String.format("INFO: %d \n", infoCount));
        summary.append(String.format("WARNING: %d \n", warningCount));
        summary.append(String.format("ERROR: %d \n", errorCount));
        summary.append(String.format("LAST REGISTER: %s \n", logs.getLast().getDate()));

        return summary.toString();
    }

    private void moveProcessedLogs() throws IOException {
        for (Path path : processedLogs) {
            Files.createDirectories(SOURCE_DATA.resolve("processed"));
            Files.move(path, SOURCE_DATA.resolve("processed").resolve(path.getFileName()));
        }
    }

    private void saveReport(String report) throws IOException {
        Path reportsPath = Files.createDirectories(SOURCE_DATA.resolve("reports"));
        Path file = Files.createFile(reportsPath.resolve(String.format("report_%s.txt", LocalTime.now().getNano())));
        try(BufferedWriter writer = Files.newBufferedWriter(file)) {
            writer.write(report);
        }
    }

    public void generateReport() {
        try {
            List<Log> logs = this.getLogs();
            if (logs.isEmpty()) throw new NullPointerException("There is no logs");
            String report = this.processLogs(logs);
            this.moveProcessedLogs();
            this.saveReport(report);
        } catch (IOException | NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }
}
