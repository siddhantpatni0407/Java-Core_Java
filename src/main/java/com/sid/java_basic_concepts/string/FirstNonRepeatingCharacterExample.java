package com.sid.java_basic_concepts.string;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Finds the first character occurring exactly once.
 */
public class FirstNonRepeatingCharacterExample {
    public static Optional<Character> firstUnique(String value) {
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char ch : value.toCharArray()) counts.merge(ch, 1, Integer::sum);
        return counts.entrySet().stream().filter(e -> e.getValue() == 1).map(Map.Entry::getKey).findFirst();
    }

    public static void main(String[] args) {
        System.out.println(firstUnique("swiss").orElse(null));
    }
}