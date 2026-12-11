package com.sid.database_operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Connects to MySQL and reads employee records using JDBC. */
public class MySQLConnection {
    public static void main(String[] args) {
        String sql = "SELECT id, name, department, salary FROM employee ORDER BY id";
        try (Connection connection = DatabaseConnection.open();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                System.out.printf("%d | %s | %s | %s%n",
                        resultSet.getLong("id"),
                        resultSet.getString("name"),
                        resultSet.getString("department"),
                        resultSet.getBigDecimal("salary"));
            }
        } catch (SQLException exception) {
            System.err.println("MySQL connection/query failed: " + exception.getMessage());
        }
    }
}
