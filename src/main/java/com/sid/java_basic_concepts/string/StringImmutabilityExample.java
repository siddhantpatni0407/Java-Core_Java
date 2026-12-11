package com.sid.java_basic_concepts.string;

/**
 * Demonstrates String immutability: operations create new String objects.
 */
public class StringImmutabilityExample {
    public static void main(String[] args) {
        String original = "Java";
        String changed = original.concat(" Programming");
        System.out.println("Original: " + original);
        System.out.println("New value: " + changed);
        System.out.println("Same reference: " + (original == changed));
    }
}