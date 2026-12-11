package com.sid.basic_programs;

import java.util.LinkedHashMap;
import java.util.Map;

/** Count character occurrences while preserving their first-seen order. */
public class CharacterFrequency {
    public static Map<Character, Integer> countCharacters(String input) {
        Map<Character, Integer> frequencies = new LinkedHashMap<>();
        if (input == null) {
            return frequencies;
        }
        for (char character : input.toCharArray()) {
            frequencies.merge(character, 1, Integer::sum);
        }
        return frequencies;
    }

    public static void main(String[] args) {
        System.out.println(countCharacters("programming")); // {p=1, r=2, ...}
    }
}
