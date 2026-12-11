package com.sid.java17.features.language;

/**
 * Java 16+: records are concise data carriers with value-based equality.
 */
public class RecordsExample {
    record Employee(long id, String name, String department) {
        Employee {
            if (id <= 0) throw new IllegalArgumentException("id must be positive");
            if (name == null || name.isBlank()) throw new IllegalArgumentException("name is required");
        }
    }

    public static void main(String[] args) {
        Employee employee = new Employee(101, "Aarav", "Engineering");
        System.out.println(employee.name());
        System.out.println(employee);
        System.out.println(employee.equals(new Employee(101, "Aarav", "Engineering")));
    }
}
