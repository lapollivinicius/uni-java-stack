package advanced.database.dao.tests;

import advanced.database.dao.DAO;
import advanced.database.dao.DAOException;
import advanced.database.dao.DatabaseConnection;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class CustomerDAO extends DAO<Customer, Long> {

    public CustomerDAO(DatabaseConnection connection) {
        super(connection);
    }

    @Override
    public int create(Customer obj) throws SQLException {
        String query = """
                INSERT INTO customers (name, email)
                VALUES (?, ?);
                """;
        try (PreparedStatement stmt = connection.statement(query)) {
            stmt.setString(1, obj.getName());
            stmt.setString(2, obj.getEmail());
            return connection.update(stmt);
        } catch(SQLException e) {
            throw new DAOException("error to create a customer");
        }
    }

    @Override
    public Optional<Customer> read(Long id) {
        return super.read(id);
    }

    @Override
    public int update(Customer obj) {
        return super.update(obj);
    }

    @Override
    public int delete(Customer obj) {
        return super.delete(obj);
    }

    @Override
    public List<Customer> list() {
        return super.list();
    }

    @Override
    public int count() {
        return super.count();
    }
}
