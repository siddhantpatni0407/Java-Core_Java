package com.sid.database_operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Demonstrates limit/offset pagination with bound parameters. */
public class JdbcPaginationExample {
    public static void printPage(Connection connection, int pageNumber, int pageSize)
            throws SQLException {
        if (pageNumber < 1 || pageSize < 1) {
            throw new IllegalArgumentException("Page number and page size must be positive");
        }
        int offset = Math.multiplyExact(pageNumber - 1, pageSize);
        String sql = "SELECT id, name, department, salary FROM employee ORDER BY id LIMIT ? OFFSET ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, pageSize);
            statement.setInt(2, offset);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    System.out.printf("%d | %s | %s | %s%n",
                            resultSet.getLong("id"), resultSet.getString("name"),
                            resultSet.getString("department"), resultSet.getBigDecimal("salary"));
                }
            }
        }
    }

    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.open()) {
            printPage(connection, 1, 10);
        } catch (SQLException | IllegalArgumentException exception) {
            System.err.println("Pagination example failed: " + exception.getMessage());
        }
    }
}
