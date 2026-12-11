package com.sid.java_basic_concepts.string;

/**
 * Demonstrates commonly used String methods.
 */
public class StringMethodsExample {
    public static void main(String[] args) {
        String text = "  Java Programming  ";
        System.out.println("length: " + text.length());
        System.out.println("trim: [" + text.trim() + "]");
        System.out.println("strip: [" + text.strip() + "]");
        System.out.println("substring: " + text.substring(2, 6));
        System.out.println("contains: " + text.contains("Program"));
        System.out.println("replace: " + text.replace("Java", "Core Java"));
        System.out.println("split: " + String.join("|", "one,two,three".split(",")));
    }
}