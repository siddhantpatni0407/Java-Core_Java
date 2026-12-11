package com.sid.java_basic_concepts.string;

/**
 * Validates common input formats with regular expressions.
 */
public class StringRegexValidationExample {
    public static boolean isValidEmail(String value) {
        return value != null && value.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public static boolean containsOnlyDigits(String value) {
        return value != null && value.matches("\\d+");
    }

    public static void main(String[] args) {
        System.out.println(isValidEmail("user@example.com"));
        System.out.println(containsOnlyDigits("123456"));
    }
}