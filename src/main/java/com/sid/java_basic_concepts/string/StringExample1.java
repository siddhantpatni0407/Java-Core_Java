package com.sid.java_basic_concepts.string;

/**
 * Demonstrates String literals, heap objects and String.intern().
 */
public class StringExample1 {
    public static void main(String[] args) {
        String s1 = new String("Hello");
        String s2 = "Hello";
        String s3 = s1.intern();

        System.out.println("s1 == s2: " + (s1 == s2)); // false: different references
        System.out.println("s2 == s3: " + (s2 == s3)); // true: same pooled reference
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true: same content
    }
}
