package com.sid.java_basic_concepts.string;

import java.util.Arrays;

/**
 * Checks whether two strings contain the same characters, ignoring spaces and case.
 */
public class AnagramStringsExample {
    public static boolean areAnagrams(String first, String second) {
        if (first == null || second == null) return false;
        char[] a = first.replaceAll("\\s+", "").toLowerCase().toCharArray();
        char[] b = second.replaceAll("\\s+", "").toLowerCase().toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    public static void main(String[] args) {
        System.out.println(areAnagrams("Dormitory", "Dirty room"));
    }
}