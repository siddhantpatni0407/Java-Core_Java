package com.sid.java17.features.language;

/**
 * Text blocks provide readable multi-line string literals.
 */
public class TextBlocksExample {
    public static void main(String[] args) {
        String json = """
                {
                  "name": "Java",
                  "version": 17
                }
                """;
        System.out.println(json);
    }
}
