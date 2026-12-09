package com.sid.interview_questions;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Finds the K most frequently searched keywords.
 *
 * Ranking:
 * 1. Higher search count comes first.
 * 2. If counts are equal, keywords are ordered alphabetically.
 *
 * recordSearch: O(1) average time.
 * topK: O(U log U) time, where U is the number of distinct keywords.
 *
 * The public methods are synchronized to keep each operation thread-safe.
 *
 * @author Siddhant Patni
 */
public class TopKFrequentSearchKeywords {

    private final Map<String, Long> searchRecords = new HashMap<>();

    /**
     * Records one search for the supplied keyword.
     *
     * @param keyword searched keyword; null is not accepted
     */
    public synchronized void recordSearch(String keyword) {
        if (keyword == null) {
            throw new IllegalArgumentException("Keyword must not be null");
        }
        searchRecords.merge(keyword, 1L, Long::sum);
    }

    /**
     * Returns up to k most frequently searched keywords.
     *
     * @param k maximum number of keywords to return
     * @return keywords ordered by descending count, then alphabetically
     */
    public synchronized List<String> topK(int k) {
        if (k <= 0 || searchRecords.isEmpty()) {
            return new ArrayList<>();
        }

        List<Map.Entry<String, Long>> ranked = new ArrayList<>(searchRecords.entrySet());
        ranked.sort(
                Comparator.<Map.Entry<String, Long>>comparingLong(Map.Entry::getValue)
                        .reversed()
                        .thenComparing(Map.Entry::getKey)
        );

        List<String> result = new ArrayList<>(Math.min(k, ranked.size()));
        for (Map.Entry<String, Long> entry : ranked) {
            if (result.size() == k) {
                break;
            }
            result.add(entry.getKey());
        }
        return result;
    }

    public static void main(String[] args) {
        TopKFrequentSearchKeywords service = new TopKFrequentSearchKeywords();

        service.recordSearch("apple");
        service.recordSearch("banana");
        service.recordSearch("apple");
        service.recordSearch("apple");
        service.recordSearch("orange");
        service.recordSearch("banana");

        System.out.println("Top 2: " + service.topK(2));
        // [apple, banana]

        service.recordSearch("orange");
        service.recordSearch("orange");
        service.recordSearch("orange");

        System.out.println("Top 2: " + service.topK(2));
        // [orange, apple]

        service.recordSearch("banana");
        service.recordSearch("banana");

        System.out.println("Top 3: " + service.topK(3));
        // [banana, orange, apple] - banana and orange both have 4 searches.
    }
}
