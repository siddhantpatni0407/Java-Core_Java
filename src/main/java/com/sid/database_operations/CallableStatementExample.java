package com.sid.database_operations;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

/**
 * Calls a stored procedure named get_employee_salary(IN employee_id, OUT salary).
 *
 * Create the procedure in your database before running this example. Procedure syntax
 * differs between MySQL and PostgreSQL.
 */
public class CallableStatementExample {
    public static BigDecimal getSalary(Connection connection, long employeeId) throws SQLException {
        try (CallableStatement statement =
                     connection.prepareCall("{ call get_employee_salary(?, ?) }")) {
            statement.setLong(1, employeeId);
            statement.registerOutParameter(2, Types.DECIMAL);
            statement.execute();
            return statement.getBigDecimal(2);
        }
    }

    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.open()) {
            BigDecimal salary = getSalary(connection, args.length == 0 ? 1 : Long.parseLong(args[0]));
            System.out.println("Employee salary: " + salary);
        } catch (SQLException | NumberFormatException exception) {
            System.err.println("CallableStatement example failed: " + exception.getMessage());
        }
    }
}
