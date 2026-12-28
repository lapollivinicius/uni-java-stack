package advanced.database.dao.tests;

import advanced.database.dao.DAOException;
import advanced.database.dao.DatabaseConnection;
import advanced.database.dao.DatabaseConnectionFactory;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        try (DatabaseConnection connection = DatabaseConnectionFactory.getConnection()) {
            Customer customer = new Customer(10, "abby", "abby@email.com");
            CustomerDAO dao = new CustomerDAO(connection);

            dao.create(customer);

        } catch (SQLException e) {
            throw new DAOException(e);
        }


    }

}
