package com.sid.basic_programs;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/** Find the first character that occurs exactly once in a string. */
public class FirstNonRepeatingCharacter {
    public static Optional<Character> findFirst(String input) {
        if (input == null || input.isEmpty()) {
            return Optional.empty();
        }
        Map<Character, Integer> frequencies = new LinkedHashMap<>();
        for (char character : input.toCharArray()) {
            frequencies.merge(character, 1, Integer::sum);
        }
        return frequencies.entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst();
    }

    public static void main(String[] args) {
        System.out.println(findFirst("swiss").orElse(null)); // w
    }
}
