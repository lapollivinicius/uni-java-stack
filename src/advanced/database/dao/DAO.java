package advanced.database.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public abstract class DAO<T, U> {

    protected final DatabaseConnection connection;

    public DAO(DatabaseConnection connection) {
        this.connection = connection;
    }

    public int create(T obj) throws SQLException {
        throw new UnsupportedOperationException();
    }

    public Optional<T> read(U id) {
        throw new UnsupportedOperationException();
    }

    public int update(T obj) {
        throw new UnsupportedOperationException();
    }

    public int delete(T obj) {
        throw new UnsupportedOperationException();
    }

    public List<T> list() {
        throw new UnsupportedOperationException();
    }

    public int count() {
        throw new UnsupportedOperationException();
    }

}
