package com.sid.java21.features.language;

/**
 * Java 21: guarded patterns use when to add conditions to a switch pattern.
 */
public class PatternMatchingSwitchGuardExample {
    static String classify(Object value) {
        return switch (value) {
            case Integer number when number < 0 -> "Negative integer";
            case Integer number when number == 0 -> "Zero";
            case Integer number -> "Positive integer";
            case String text when text.isBlank() -> "Blank text";
            case String text -> "Text with " + text.length() + " characters";
            case null -> "null";
            default -> "Other value";
        };
    }

    public static void main(String[] args) {
        System.out.println(classify(-10));
        System.out.println(classify(0));
        System.out.println(classify("Java 21"));
    }
}