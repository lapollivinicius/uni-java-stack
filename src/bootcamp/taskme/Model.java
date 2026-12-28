package bootcamp.taskme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Model {

    // i preferred to use just one CRUD at the model - to explore in services
    // i know that it's dumb

    private final Connection DATABASE =
            DatabaseFactory.loadDatabase();

    public boolean create(Task task) throws SQLException {
        String query = """
                INSERT INTO tasks (description, deadline)
                VALUES (?, ?);
                """;
        try (PreparedStatement stmt = DATABASE.prepareStatement(query)) {
            stmt.setString(1, task.getDescription());
            stmt.setInt(2, task.getDeadline());
            return stmt.execute();
        }
    }

    public Optional<Task> read(int id) throws SQLException {
        String query = """
                SELECT * FROM tasks WHERE id = ?;
                """;
        try (PreparedStatement stmt = DATABASE.prepareStatement(query)) {
            stmt.setInt(1, id);
            ResultSet result = stmt.executeQuery();

            if (!result.next()) return Optional.empty();

            return Optional.of(new Task(
                    result.getInt("id"),
                    result.getString("description"),
                    result.getInt("deadline"),
                    result.getBoolean("checked"),
                    result.getTimestamp("created_at").toLocalDateTime()
            ));

        }
    }

    public List<Task> readAll() throws SQLException {
        String query = """
                SELECT * FROM tasks
                ORDER BY id
                LIMIT 10;
                """;
        List<Task> tasks = new ArrayList<>();
        try (PreparedStatement stmt = DATABASE.prepareStatement(query)) {
            ResultSet result = stmt.executeQuery();
            while (result.next()) {
                tasks.add(new Task(
                        result.getInt("id"),
                        result.getString("description"),
                        result.getInt("deadline"),
                        result.getBoolean("checked"),
                        result.getTimestamp("created_at").toLocalDateTime()
                ));
            }
        }
        return tasks;
    }

    public boolean update(Task task) throws SQLException {
        String query = """
                UPDATE tasks
                SET description = ?, deadline = ?, checked = ?
                WHERE id = ?;
                """;
        try (PreparedStatement stmt = DATABASE.prepareStatement(query)) {
            stmt.setString(1, task.getDescription());
            stmt.setInt(2, task.getDeadline());
            stmt.setBoolean(3, task.isChecked());
            stmt.setInt(4, task.getId());
            return stmt.execute();
        }
    }

    public boolean delete(int id) throws SQLException {
        String query = """
                DELETE FROM tasks
                WHERE id = ?;
                """;
        try (PreparedStatement stmt = DATABASE.prepareStatement(query)) {
            stmt.setInt(1, id);
            return stmt.execute();
        }
    }

}
