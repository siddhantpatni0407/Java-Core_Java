package com.sid.java21.features.language;

/**
 * Java 21: finalized pattern matching for switch.
 */
public class PatternMatchingSwitchExample {
    static String describe(Object value) {
        return switch (value) {
            case Integer number -> "Integer: " + number;
            case String text -> "String: " + text;
            case null -> "null";
            default -> "Unknown type";
        };
    }

    public static void main(String[] args) {
        System.out.println(describe(123));
        System.out.println(describe("Java 21"));
    }
}