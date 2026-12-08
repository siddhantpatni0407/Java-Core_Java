package com.sid.interview_questions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Sort employees by salary descending, then by name ascending.
 */
public class SortEmployeesUsingComparator {
    static class Employee {
        private final String name;
        private final double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return name + " - " + salary;
        }
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(new Employee("Amit", 65000),
                new Employee("Neha", 85000), new Employee("Rahul", 85000), new Employee("Priya", 72000));

        employees
                .stream()
                .sorted(Comparator.comparingDouble((Employee e) -> e.salary)
                        .reversed()
                        .thenComparing(e -> e.name))
                .forEach(System.out::println);
    }
}
