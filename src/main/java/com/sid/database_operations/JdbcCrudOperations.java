package com.sid.database_operations;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates Create, Read, Update and Delete using JDBC PreparedStatement.
 *
 * Expected table:
 * employee(id BIGINT PRIMARY KEY, name VARCHAR(100), department VARCHAR(80), salary DECIMAL(12,2))
 */
public class JdbcCrudOperations {
    public record Employee(long id, String name, String department, BigDecimal salary) {
    }

    public static void create(Connection connection, Employee employee) throws SQLException {
        String sql = "INSERT INTO employee (id, name, department, salary) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, employee.id());
            statement.setString(2, employee.name());
            statement.setString(3, employee.department());
            statement.setBigDecimal(4, employee.salary());
            statement.executeUpdate();
        }
    }

    public static List<Employee> findAll(Connection connection) throws SQLException {
        String sql = "SELECT id, name, department, salary FROM employee ORDER BY id";
        List<Employee> employees = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                employees.add(new Employee(
                        resultSet.getLong("id"),
                        resultSet.getString("name"),
                        resultSet.getString("department"),
                        resultSet.getBigDecimal("salary")));
            }
        }
        return employees;
    }

    public static boolean updateSalary(Connection connection, long employeeId,
                                        BigDecimal salary) throws SQLException {
        String sql = "UPDATE employee SET salary = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBigDecimal(1, salary);
            statement.setLong(2, employeeId);
            return statement.executeUpdate() == 1;
        }
    }

    public static boolean delete(Connection connection, long employeeId) throws SQLException {
        String sql = "DELETE FROM employee WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, employeeId);
            return statement.executeUpdate() == 1;
        }
    }

    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.open()) {
            findAll(connection).forEach(System.out::println);
        } catch (SQLException exception) {
            System.err.println("CRUD example failed: " + exception.getMessage());
        }
    }
}
