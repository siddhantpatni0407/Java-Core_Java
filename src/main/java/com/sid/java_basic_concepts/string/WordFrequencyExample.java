package com.sid.java_basic_concepts.string;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Counts words case-insensitively and preserves first-seen word order.
 */
public class WordFrequencyExample {
    public static Map<String, Integer> countWords(String sentence) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        if (sentence == null || sentence.isBlank()) return counts;
        for (String word : sentence.toLowerCase().split("[^\\p{Alnum}]+"))
            if (!word.isEmpty()) counts.merge(word, 1, Integer::sum);
        return counts;
    }

    public static void main(String[] args) {
        System.out.println(countWords("Java is great; Java is powerful."));
    }
}