/**
 * Given an array of daily temperatures, it returns an array where each element
 * indicates the number of days until a warmer temperature. If no warmer day exists, the value is 0.
 *
 * <p>Example:
 * Input: temperatures = [73,76,75,71,69,72,76,73]
 * Output: [1,0,4,2,1,1,0,0]
 */
package com.sid.interview_questions;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Find Top 3 Highest-Paid Employees in Each Department Using Java 8
 * Scenario:
 * <p>
 * Consider a large collection of employee records. Each employee has the following attributes:
 * - Employee ID
 * - Employee Name
 * - Department
 * - Salary
 * Write a Java 8 program to find the top 3 highest-paid employees in each department using Stream API.
 * <p>
 * Requirements:
 * 1. Group employees department-wise.
 * 2. Sort employees by salary in descending order within each department.
 * 3. Retrieve the top 3 highest-paid employees from each department.
 * 4. Display employee details department-wise.
 * 5. Use Java 8 features and a single Java class file.
 * 6. Use Java record instead of a separate Employee class.
 */
public final class TopThreeHighestPaidEmployeesByDepartment {

    // Employee record
    record Employee(
            int id,
            String name,
            String department,
            double salary
    ) {
    }

    public static void main(String[] args) {

        // Employee records
        List<Employee> employees = Arrays.asList(

                new Employee(1, "Shyam", "IT", 120000),
                new Employee(2, "Rahul", "IT", 100000),
                new Employee(3, "Amit", "IT", 90000),
                new Employee(4, "Karan", "IT", 80000),
                new Employee(5, "Rohit", "IT", 70000),

                new Employee(6, "Priya", "HR", 110000),
                new Employee(7, "Neha", "HR", 95000),
                new Employee(8, "Sneha", "HR", 85000),
                new Employee(9, "Pooja", "HR", 75000),

                new Employee(10, "Raj", "Finance", 130000),
                new Employee(11, "Amit", "Finance", 115000),
                new Employee(12, "Vijay", "Finance", 105000)
        );

        // Find top 3 highest-paid employees department-wise

        Map<String, List<Employee>> result =
                employees
                        .stream()
                        .collect(Collectors.groupingBy(
                                Employee::department,
                                Collectors.collectingAndThen(
                                        Collectors.toList(),
                                        list -> list.stream()
                                                .sorted(
                                                        Comparator.comparingDouble(
                                                                Employee::salary
                                                        ).reversed()
                                                )
                                                .limit(3)
                                                .collect(Collectors.toList())
                                )
                        ));
        // Display result
        result.forEach((department, employeeList) -> {

            employeeList.forEach(System.out::println);
        });
    }
}
