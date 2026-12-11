package com.sid.basic_programs;

/** Remove all whitespace characters from a string. */
public class RemoveWhitespace {
    public static String removeWhitespace(String input) {
        return input == null ? null : input.replaceAll("\\s+", "");
    }

    public static void main(String[] args) {
        System.out.println(removeWhitespace("Java Collections Framework")); // JavaCollectionsFramework
    }
}
