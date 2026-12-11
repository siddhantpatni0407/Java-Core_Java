package com.sid.java_basic_concepts.string;

/**
 * Reverses a string using StringBuilder.
 */
public class ReverseStringExample {
    public static String reverse(String value) {
        if (value == null) throw new IllegalArgumentException("value cannot be null");
        return new StringBuilder(value).reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(reverse("Siddhant"));
    }
}