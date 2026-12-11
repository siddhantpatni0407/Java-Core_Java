package com.sid.java_basic_concepts.string;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Counts character frequency while preserving first-seen order.
 */
public class CharacterFrequencyExample {
    public static Map<Character, Integer> frequency(String value) {
        Map<Character, Integer> result = new LinkedHashMap<>();
        for (char ch : value.toCharArray()) result.merge(ch, 1, Integer::sum);
        return result;
    }

    public static void main(String[] args) {
        System.out.println(frequency("programming"));
    }
}