package advanced.database.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConnection {

    public static void main(String[] args) throws SQLException {

        String url = "jdbc:postgresql://localhost:5432/app_db";
        String user = "admin";
        String pass = "admin123";

        Connection conn = DriverManager.getConnection(url, user, pass);
        System.out.println("Connected...");
        conn.close();

    }

}
