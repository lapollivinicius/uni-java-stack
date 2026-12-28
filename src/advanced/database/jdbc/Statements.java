package advanced.database.jdbc;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Statements {

    public static void main(String[] args) throws SQLException {

        String url = "jdbc:postgresql://localhost:5432/app_db";
        String user = "admin";
        String pass = "admin123";

        try (Connection db = DriverManager.getConnection(url, user, pass)) {
            createTable(db);
            insert(db);
            update(db);
            delete(db);
            getNames(db).forEach(System.out::println);
        }

    }

    public static boolean createTable(Connection db) throws SQLException {
        String query = """
                CREATE TABLE IF NOT EXISTS customers (
                    id BIGSERIAL PRIMARY KEY,
                    name VARCHAR(100) NOT NULL,
                    email VARCHAR(150) NOT NULL UNIQUE,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                );
                """;

        try (Statement stmt = db.createStatement()) {
            return stmt.execute(query);
        }

    }

    public static boolean insert(Connection db) throws SQLException {
        String query = """
                INSERT INTO customers (name, email) VALUES
                ('John Doe', 'john@email.com'),
                ('Mary Smith', 'mary@email.com'),
                ('Peter Parker', 'peter@email.com'),
                ('Ana Costa', 'ana@email.com');
                """;

        try (Statement stmt = db.createStatement()) {
            return stmt.execute(query);
        }
    }

    public static boolean update(Connection db) throws SQLException {
        String query = """
                UPDATE customers
                SET name = 'John Updated',
                    email = 'john.updated@email.com'
                WHERE id = 1;
                """;

        try (Statement stmt = db.createStatement()) {
            return stmt.execute(query);
        }
    }

    public static boolean delete(Connection db) throws SQLException {
        String query = """
                DELETE FROM customers
                WHERE id = 4;
                """;

        try (Statement stmt = db.createStatement()) {
            return stmt.execute(query);
        }
    }

    public static List<String> getNames(Connection db) throws SQLException {
        String query = """
                SELECT name FROM customers;
                """;

        List<String> names = new ArrayList<>();

        try (Statement stmt = db.createStatement()) {

            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                names.add(result.getString("name"));
            }

        }

        return names;
    }

}
