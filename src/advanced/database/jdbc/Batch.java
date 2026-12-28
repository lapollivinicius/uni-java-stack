package advanced.database.jdbc;

import java.sql.*;

public class Batch {

    public static void main(String[] args) throws SQLException {

        String url = "jdbc:postgresql://localhost:5432/app_db";
        String user = "admin";
        String pass = "admin123";

        try (Connection db = DriverManager.getConnection(url, user, pass)) {
            // multipleInserts(db);
            batchUpdate(db);
        }

    }

    public static void multipleInserts(Connection db) throws SQLException {

        String query = """
                INSERT INTO numbers (numbers)
                VALUES (?);
                """;

        try (PreparedStatement stmt = db.prepareStatement(query)) {

            for (int i = 1; i <= 10; i++) {
                stmt.setInt(1, i);
                stmt.execute();
            };

        }

    }

    public static void batchUpdate(Connection db) throws SQLException {

        String query = """
                INSERT INTO numbers (numbers)
                VALUES (?);
                """;

        try (PreparedStatement stmt = db.prepareStatement(query)) {

            // we can define a limit to commit (savepoint)
            int batchMaxSize = 20;

            db.setAutoCommit(false);

            for (int i = 1; i <= 100; i++) {

                stmt.setInt(1, i);

                stmt.addBatch();

                if (i % batchMaxSize == 0) {
                    stmt.executeBatch();
                    db.commit();
                    db.setAutoCommit(false);
                }

            };

            stmt.executeBatch();
            db.commit();

        }
    }

}
