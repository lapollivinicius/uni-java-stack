package finance.utils;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

public class FileManager {

    public static void saveReport(String report, Path DataSource) throws IOException {
        Path path = DataSource.resolve("reports").resolve(String.format("report_%d.txt", LocalDateTime.now().getNano()));
        Files.createFile(path);
        BufferedWriter writer = Files.newBufferedWriter(path);
        writer.write(report);
        writer.close();
    }

    public static void saveTransactions(String transactions, Path DataSource) throws IOException {
        Path path = DataSource.resolve("transactions").resolve(String.format("transaction_%d.json", LocalDateTime.now().getNano()));
        Files.createFile(path);
        BufferedWriter writer = Files.newBufferedWriter(path);
        writer.write(transactions);
        writer.close();
    }

}
