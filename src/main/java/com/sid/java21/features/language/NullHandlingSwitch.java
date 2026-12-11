package com.sid.java21.features.language;

/**
 * Java 21: pattern matching for switch supports an explicit null case.
 */
public class NullHandlingSwitch {
    public static void main(String[] args) {
        Object value = null;
        String result = switch (value) {
            case null -> "Object is null";
            case String text -> "String: " + text;
            case Integer number -> "Integer: " + number;
            default -> "Unknown type";
        };
        System.out.println(result);
    }
}