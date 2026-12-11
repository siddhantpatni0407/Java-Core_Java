package com.sid.java21.features.strings;

/**
 * String methods used in Java 21; stripIndent/translateEscapes date from earlier releases.
 */
public class StringEnhancementsExample {
    public static void main(String[] args) {
        String escaped = "Hello\\nWorld";
        System.out.println(escaped.translateEscapes());
        String indented = "    Hello\n    World";
        System.out.println(indented.stripIndent());
        System.out.println("Java 21".formatted());
    }
}