package com.sid.interview_questions;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Filter employees using multiple predicates with Java 8 Streams.
 *
 * @author Siddhant Patni
 */
public class FilterEmployeesUsingPredicate {

    static class Employee {
        private final String name;
        private final int age;
        private final double salary;

        Employee(String name, int age, double salary) {
            this.name = name;
            this.age = age;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return name + " (age=" + age + ", salary=" + salary + ")";
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Amit", 29, 65000),
                new Employee("Neha", 24, 52000),
                new Employee("Rahul", 35, 85000),
                new Employee("Priya", 31, 48000)
        );

        Predicate<Employee> ageCondition = employee -> employee.age >= 28;
        Predicate<Employee> salaryCondition = employee -> employee.salary >= 60000;

        List<Employee> filteredEmployees = employees.stream()
                .filter(ageCondition.and(salaryCondition))
                .collect(Collectors.toList());

        filteredEmployees.forEach(System.out::println);
    }
}
