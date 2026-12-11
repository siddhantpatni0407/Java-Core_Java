package com.sid.java_basic_concepts.string;

/**
 * Checks string rotation using the doubled-string technique.
 */
public class StringRotationExample {
    public static boolean isRotation(String first, String second) {
        return first != null && second != null && first.length() == second.length()
                && (first + first).contains(second);
    }

    public static void main(String[] args) {
        System.out.println(isRotation("ABCD", "CDAB"));
    }
}