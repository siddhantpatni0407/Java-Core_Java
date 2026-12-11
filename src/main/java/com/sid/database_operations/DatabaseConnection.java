package com.sid.database_operations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Shared JDBC connection configuration for the database examples.
 *
 * Configure DB_URL, DB_USERNAME and DB_PASSWORD as environment variables.
 * Defaults target a local MySQL database named "sid".
 */
public final class DatabaseConnection {
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/sid";

    private DatabaseConnection() {
    }

    public static Connection open() throws SQLException {
        String url = environmentOrDefault("DB_URL", DEFAULT_URL);
        String username = environmentOrDefault("DB_USERNAME", "root");
        String password = environmentOrDefault("DB_PASSWORD", "");
        return DriverManager.getConnection(url, username, password);
    }

    private static String environmentOrDefault(String key, String defaultValue) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
