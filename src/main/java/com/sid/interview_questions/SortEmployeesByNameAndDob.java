/**
 * Sort a list of Employee objects first by employee name (alphabetically), and then by date of birth (DOB) using Java Stream API.
 */
package com.sid.interview_questions;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author Siddhant Patni
 */
class EmployeeDobDetails {
    private int empId;
    private String name;
    private LocalDate dob;
    private LocalDate doj;
    private String project;

    // Constructor
    public EmployeeDobDetails(int empId, String name, LocalDate dob, LocalDate doj, String project) {
        this.empId = empId;
        this.name = name;
        this.dob = dob;
        this.doj = doj;
        this.project = project;
    }

    // Getters
    public String getName() {
        return name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", name='" + name + '\'' +
                ", dob=" + dob +
                ", doj=" + doj +
                ", project='" + project + '\'' +
                '}';
    }
}

public class SortEmployeesByNameAndDob {

    public static void main(String[] args) {

        List<EmployeeDobDetails> employees = Arrays.asList(
                new EmployeeDobDetails(101, "Alice", LocalDate.of(1990, 5, 21), LocalDate.of(2020, 3, 1), "Project A"),
                new EmployeeDobDetails(102, "Bob", LocalDate.of(1989, 7, 10), LocalDate.of(2019, 8, 15), "Project B"),
                new EmployeeDobDetails(103, "Alice", LocalDate.of(1985, 12, 11), LocalDate.of(2018, 1, 5), "Project C"),
                new EmployeeDobDetails(104, "David", LocalDate.of(1992, 4, 30), LocalDate.of(2021, 6, 20), "Project D")
        );

        // Sort by name, then by DOB
        List<EmployeeDobDetails> sortedEmployees = employees.stream()
                .sorted(Comparator.comparing(EmployeeDobDetails::getName)
                        .thenComparing(EmployeeDobDetails::getDob))
                .collect(Collectors.toList());

        // Output
        sortedEmployees.forEach(System.out::println);
    }

}