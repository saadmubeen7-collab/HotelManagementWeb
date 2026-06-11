package com.hotelmanagement.repository.jdbc;
import com.hotelmanagement.config.JPAUtil;
import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.UserRole;
import com.hotelmanagement.config.DBConnection;
import com.hotelmanagement.exception.DataAccessException;
import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.repository.CustomerRepository;
import jakarta.persistence.EntityManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerJDBCRepository implements CustomerRepository {

    @Override
    public void save(Customer customer) {

        String sql = """
        INSERT INTO customers
        (name, email, phone, password_hash, role)
        VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, customer.getName());
            preparedStatement.setString(2, customer.getEmail());
            preparedStatement.setString(3, customer.getPhone());
            preparedStatement.setString(4, customer.getPassword());
            preparedStatement.setString(5, customer.getRole().name());
            preparedStatement.executeUpdate();

        } catch (SQLException e) {

            throw new DataAccessException("Failed to save customer", e);
        }
    }

    @Override
    public Optional<Customer> findById(Long customerId) {

        String sql = """
            SELECT *
            FROM customers
            WHERE customer_id = ?
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement =
                     connection.prepareStatement(sql)) {

            preparedStatement.setLong(
                    1,
                    customerId
            );

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            if (resultSet.next()) {

                Customer customer =
                        mapResultSet(resultSet);

                return Optional.of(customer);
            }

        } catch (SQLException e) {

            throw new DataAccessException(
                    "Failed to fetch customer",
                    e
            );
        }

        return Optional.empty();
    }
    @Override
    public Optional<Customer> findByEmail(String email) {

        String sql = """
                SELECT *
                FROM customers
                WHERE email = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, email);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Customer customer = mapResultSet(resultSet);
                return Optional.of(customer);
            }

        } catch (SQLException e) {

            throw new DataAccessException("Failed to fetch customer by email", e);
        }

        return Optional.empty();
    }

    @Override
    public List<Customer> findAll() {

        List<Customer> customers = new ArrayList<>();

        String sql = """
                SELECT *
                FROM customers
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                customers.add(mapResultSet(resultSet)
                );
            }

        } catch (SQLException e) {

            throw new DataAccessException("Failed to fetch customers", e);
        }

        return customers;
    }

    @Override
    public void update(Customer customer) {

        String sql = """
                UPDATE customers
                SET name = ?,
                    email = ?,
                    phone = ?,
                    password_hash = ?
                WHERE customer_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, customer.getName());
            preparedStatement.setString(2, customer.getEmail());
            preparedStatement.setString(3, customer.getPhone());
            preparedStatement.setString(4, customer.getPassword());
            preparedStatement.setLong(5, customer.getCustomerId());
            preparedStatement.executeUpdate();

        } catch (SQLException e) {

            throw new DataAccessException("Failed to update customer", e);
        }
    }

    @Override
    public void delete(Long customerId) {

        String sql = """
                DELETE FROM customers
                WHERE customer_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setLong(1, customerId);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {

            throw new DataAccessException("Failed to delete customer", e);
        }
    }

    private Customer mapResultSet(ResultSet resultSet)
            throws SQLException {

        Customer customer = new Customer();

        customer.setCustomerId(
                resultSet.getLong("customer_id")
        );

        customer.setName(
                resultSet.getString("name")
        );

        customer.setEmail(
                resultSet.getString("email")
        );

        customer.setPhone(
                resultSet.getString("phone")
        );

        customer.setPassword(
                resultSet.getString("password_hash")
        );

        customer.setRole(
                UserRole.valueOf(
                        resultSet.getString("role")
                )
        );

        return customer;
    }
}