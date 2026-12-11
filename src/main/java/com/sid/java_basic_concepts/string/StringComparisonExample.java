package com.sid.java_basic_concepts.string;

/**
 * Demonstrates ==, equals(), equalsIgnoreCase() and compareTo().
 */
public class StringComparisonExample {
    public static void main(String[] args) {
        String first = new String("Java");
        String second = "Java";
        System.out.println("== compares references: " + (first == second));
        System.out.println("equals compares content: " + first.equals(second));
        System.out.println("Ignore case: " + "JAVA".equalsIgnoreCase("java"));
        System.out.println("Lexicographical comparison: " + "apple".compareTo("banana"));
    }
}