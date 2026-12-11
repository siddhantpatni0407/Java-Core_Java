package com.sid.java_basic_concepts.string;

/**
 * Shows the difference between UTF-16 char units and Unicode code points.
 */
public class UnicodeCodePointExample {
    public static void main(String[] args) {
        String value = "A😊B";
        System.out.println("UTF-16 code units: " + value.length());
        System.out.println("Unicode code points: " + value.codePointCount(0, value.length()));
        value.codePoints().forEach(cp -> System.out.printf("U+%04X%n", cp));
    }
}