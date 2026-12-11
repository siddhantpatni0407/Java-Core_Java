package com.sid.java21.features.strings;

/**
 * Demonstrates stripIndent with a text block.
 */
public class StripIndentExample {
    public static void main(String[] args) {
        String json = """
                {
                    "name": "John",
                    "age": 25
                }
                """;
        System.out.println(json.stripIndent());
    }
}