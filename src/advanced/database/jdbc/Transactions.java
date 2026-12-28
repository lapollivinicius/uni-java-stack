package advanced.database.jdbc;

import java.sql.*;

public class Transactions {

    public static void main(String[] args) throws SQLException {

        String url = "jdbc:postgresql://localhost:5432/app_db";
        String user = "admin";
        String pass = "admin123";

        try (Connection db = DriverManager.getConnection(url, user, pass)) {

            // saveOrderWithoutTransaction(db);
            saveOrderWithTransaction(db);

        }

    }

    public static void saveOrderWithoutTransaction(Connection db) throws SQLException {

        String query = """
                    INSERT INTO orders (customer_id, status)
                    VALUES (?, ?);
                    """;

        try (PreparedStatement stmt = db.prepareStatement(query)) {
            stmt.setInt(1, 1);
            stmt.setString(2, "PROCESSED");
            stmt.execute();
        };

        String query2 = """
                    INSERT INTO order_items (order_id, product_id, quantity, unit_price)
                    VALUES (?, ?, ?, ?);
                    """;

        try (PreparedStatement stmt = db.prepareStatement(query2)) {
            stmt.setInt(1, 1);
            stmt.setInt(2, 3);
            stmt.setInt(3, 5);
            stmt.setDouble(4, 36.00);
            stmt.execute();
        }

    }

    public static void saveOrderWithTransaction(Connection db) throws SQLException {

        try {
            // we need to change autocommit - we need to declare commit
            db.setAutoCommit(false);

            String query = """
                    INSERT INTO orders (customer_id, status)
                    VALUES (?, ?);
                    """;

            try (PreparedStatement stmt = db.prepareStatement(query)) {
                stmt.setInt(1, 1);
                stmt.setString(2, "PROCESSED");
                stmt.execute();
            };

            String query2 = """
                    INSERT INTO order_items (order_id, product_id, quantity, unit_price)
                    VALUES (?, ?, ?, ?);
                    """;

            try (PreparedStatement stmt = db.prepareStatement(query2)) {
                stmt.setInt(1, 1);
                stmt.setInt(2, 3);
                stmt.setInt(3, 5);
                stmt.setDouble(4, 36.00);
                stmt.execute();
            }

            // commiting - we can call the db.rollback() to go back
            db.commit();
        } catch (SQLException e) {
            db.rollback();
            throw e;
        }

    }

}
