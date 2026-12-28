package advanced.database.jdbc;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Metadata {

    public static void main(String[] args) throws SQLException {

        String url = "jdbc:postgresql://localhost:5432/app_db";
        String user = "admin";
        String pass = "admin123";

        try (Connection db = DriverManager.getConnection(url, user, pass)) {
            DatabaseMetaData metadata = db.getMetaData();

            try (ResultSet columns = metadata.getColumns(
                    null,
                    null,
                    "customers",
                    null
            )) {

                while(columns.next()) {
                    System.out.println(columns.getString("COLUMN_NAME"));
                }

            }

        }

    }

}
