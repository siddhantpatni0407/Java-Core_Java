package com.sid.interview_questions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Group employees by department using Collectors.groupingBy().
 */
public class GroupEmployeesByDepartment {
    static class Employee {
        private final String name;
        private final String department;

        Employee(String name, String department) {
            this.name = name;
            this.department = department;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(new Employee("Amit", "Engineering"),
                new Employee("Neha", "HR"), new Employee("Rahul", "Engineering"), new Employee("Priya", "Finance"));

        Map<String, List<Employee>> grouped =
                employees
                        .stream()
                        .collect(Collectors.groupingBy(e -> e.department));
        grouped
                .forEach((department, members) -> System.out.println(department + " : " + members));
    }
}
