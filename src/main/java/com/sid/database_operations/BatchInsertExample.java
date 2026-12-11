package com.sid.database_operations;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

/** Inserts multiple employee rows efficiently with JDBC batch processing. */
public class BatchInsertExample {
    public record EmployeeRow(long id, String name, String department, BigDecimal salary) {
    }

    public static int[] insertBatch(Connection connection, List<EmployeeRow> employees)
            throws SQLException {
        String sql = "INSERT INTO employee (id, name, department, salary) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            for (EmployeeRow employee : employees) {
                statement.setLong(1, employee.id());
                statement.setString(2, employee.name());
                statement.setString(3, employee.department());
                statement.setBigDecimal(4, employee.salary());
                statement.addBatch();
            }
            return statement.executeBatch();
        }
    }

    public static void main(String[] args) {
        List<EmployeeRow> employees = List.of(
                new EmployeeRow(9001, "Aarav", "Engineering", new BigDecimal("85000.00")),
                new EmployeeRow(9002, "Mira", "Finance", new BigDecimal("78000.00")));

        try (Connection connection = DatabaseConnection.open()) {
            int[] results = insertBatch(connection, employees);
            System.out.println("Batch statements processed: " + results.length);
        } catch (SQLException exception) {
            System.err.println("Batch insert failed: " + exception.getMessage());
        }
    }
}
