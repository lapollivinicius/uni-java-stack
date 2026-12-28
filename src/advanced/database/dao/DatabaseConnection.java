package advanced.database.dao;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseConnection implements AutoCloseable {

    private final Connection connection;

    private static final Logger LOG =
            LoggerFactory.getLogger(DatabaseConnection.class);

    public DatabaseConnection(Connection connection) {
        this.connection = connection;
    }

    public PreparedStatement statement(String sql) {
        try {
            return connection.prepareStatement(sql);
        } catch (SQLException e) {
            LOG.error("error getting statement");
            throw new DAOException("error getting statement");
        }
    }

    public ResultSet consult(PreparedStatement statement) {
        try {
            return statement.executeQuery();
        } catch (SQLException e) {
            LOG.error("error consult SQL");
            throw new DAOException("error consult SQL");
        }
    }

    public int update(PreparedStatement statement) {
        try {
            return statement.executeUpdate();
        } catch (SQLException e) {
            LOG.error("error update SQL");
            throw new DAOException("error update SQL", e);
        }
    }

    @Override
    public void close() {
        try {
            connection.close();
        } catch (SQLException e) {
            LOG.error("error to close database connection");
            throw new DAOException("error to close database connection", e);
        }
    }
}
