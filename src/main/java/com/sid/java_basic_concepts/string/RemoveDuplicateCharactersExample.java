package com.sid.java_basic_concepts.string;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Removes repeated characters while retaining their first occurrence order.
 */
public class RemoveDuplicateCharactersExample {
    public static String removeDuplicates(String value) {
        Set<Character> seen = new LinkedHashSet<>();
        for (char ch : value.toCharArray()) seen.add(ch);
        StringBuilder result = new StringBuilder();
        seen.forEach(result::append);
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeDuplicates("programming"));
    }
}