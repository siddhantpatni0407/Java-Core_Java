package com.sid.database_operations;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Inspects database, driver and table metadata through JDBC. */
public class JdbcMetadataExample {
    public static void printDatabaseDetails(Connection connection) throws SQLException {
        DatabaseMetaData metadata = connection.getMetaData();
        System.out.println("Database: " + metadata.getDatabaseProductName());
        System.out.println("Database version: " + metadata.getDatabaseProductVersion());
        System.out.println("JDBC driver: " + metadata.getDriverName());
        System.out.println("JDBC version: " + metadata.getJDBCMajorVersion()
                + "." + metadata.getJDBCMinorVersion());

        try (ResultSet columns = metadata.getColumns(
                connection.getCatalog(), null, "employee", null)) {
            while (columns.next()) {
                System.out.printf("%s %s (nullable=%s)%n",
                        columns.getString("COLUMN_NAME"),
                        columns.getString("TYPE_NAME"),
                        columns.getInt("NULLABLE") != DatabaseMetaData.columnNoNulls);
            }
        }
    }

    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.open()) {
            printDatabaseDetails(connection);
        } catch (SQLException exception) {
            System.err.println("Metadata example failed: " + exception.getMessage());
        }
    }
}
