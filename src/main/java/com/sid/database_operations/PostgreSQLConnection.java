package com.sid.database_operations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Connects to PostgreSQL and reads employee rows using JDBC. */
public class PostgreSQLConnection {
    public static void main(String[] args) {
        String url = environmentOrDefault("PG_DB_URL", "jdbc:postgresql://localhost:5432/sid");
        String username = environmentOrDefault("PG_DB_USERNAME", "postgres");
        String password = environmentOrDefault("PG_DB_PASSWORD", "");

        String sql = "SELECT id, name, department, salary FROM employee ORDER BY id";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                System.out.printf("%d | %s | %s | %s%n",
                        resultSet.getLong("id"), resultSet.getString("name"),
                        resultSet.getString("department"), resultSet.getBigDecimal("salary"));
            }
        } catch (SQLException exception) {
            System.err.println("PostgreSQL connection/query failed: " + exception.getMessage());
        }
    }

    private static String environmentOrDefault(String key, String defaultValue) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
