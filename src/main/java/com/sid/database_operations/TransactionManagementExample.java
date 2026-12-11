package com.sid.database_operations;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Demonstrates an atomic money transfer using commit and rollback.
 *
 * Expected table: account(account_id BIGINT PRIMARY KEY, balance DECIMAL(14,2))
 */
public class TransactionManagementExample {
    public static void transfer(Connection connection, long fromAccount, long toAccount,
                                BigDecimal amount) throws SQLException {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        boolean previousAutoCommit = connection.getAutoCommit();
        connection.setAutoCommit(false);
        try {
            int debited;
            try (PreparedStatement debit = connection.prepareStatement(
                    "UPDATE account SET balance = balance - ? WHERE account_id = ? AND balance >= ?")) {
                debit.setBigDecimal(1, amount);
                debit.setLong(2, fromAccount);
                debit.setBigDecimal(3, amount);
                debited = debit.executeUpdate();
            }
            if (debited != 1) {
                throw new SQLException("Source account not found or has insufficient funds");
            }

            try (PreparedStatement credit = connection.prepareStatement(
                    "UPDATE account SET balance = balance + ? WHERE account_id = ?")) {
                credit.setBigDecimal(1, amount);
                credit.setLong(2, toAccount);
                if (credit.executeUpdate() != 1) {
                    throw new SQLException("Destination account not found");
                }
            }
            connection.commit();
        } catch (SQLException | RuntimeException exception) {
            try {
                connection.rollback();
            } catch (SQLException rollbackException) {
                exception.addSuppressed(rollbackException);
            }
            throw exception;
        } finally {
            connection.setAutoCommit(previousAutoCommit);
        }
    }

    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.open()) {
            transfer(connection, 101, 202, new BigDecimal("500.00"));
            System.out.println("Transfer committed successfully.");
        } catch (SQLException | IllegalArgumentException exception) {
            System.err.println("Transfer failed: " + exception.getMessage());
        }
    }
}
