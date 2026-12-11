package com.sid.database_operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Demonstrates parameterized queries and safe binding of user-supplied values. */
public class PreparedStatementExample {
    public static void findEmployeesByDepartment(Connection connection, String department)
            throws SQLException {
        String sql = "SELECT id, name, department, salary FROM employee WHERE department = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, department);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    System.out.printf("%d | %s | %s | %s%n",
                            resultSet.getLong("id"),
                            resultSet.getString("name"),
                            resultSet.getString("department"),
                            resultSet.getBigDecimal("salary"));
                }
            }
        }
    }

    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.open()) {
            findEmployeesByDepartment(connection, args.length == 0 ? "Engineering" : args[0]);
        } catch (SQLException exception) {
            System.err.println("PreparedStatement example failed: " + exception.getMessage());
        }
    }
}
