package advanced.database.dao;

import io.github.cdimascio.dotenv.Dotenv;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnectionFactory {

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    private static final Logger LOG =
            LoggerFactory.getLogger(DatabaseConnectionFactory.class);

    static {
        try {
            Dotenv dotenv = Dotenv.load();
            URL = dotenv.get("DB_URL");
            USER = dotenv.get("DB_USER");
            PASSWORD = dotenv.get("DB_PASSWORD");
            LOG.info("credentials loaded");
        } catch (RuntimeException e) {
            throw new DAOException("error to load credentials");
        }
    }

    public static DatabaseConnection getConnection() {
        try {
            LOG.info("database connecting...");
            return new DatabaseConnection(DriverManager.getConnection(URL, USER, PASSWORD));
        } catch (SQLException e) {
            LOG.error("error to connect database");
            throw new DAOException("error to connect database");
        }
    }

}
