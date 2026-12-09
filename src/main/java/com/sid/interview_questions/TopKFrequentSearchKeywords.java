package com.sid.interview_questions;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Finds the K most frequently searched keywords.
 * <p>
 * Ranking:
 * 1. Higher search count comes first.
 * 2. If counts are equal, keywords are ordered alphabetically.
 * <p>
 * recordSearch: O(1) average time.
 * topK: O(U log U) time, where U is the number of distinct keywords.
 * <p>
 * The public methods are synchronized to keep each operation thread-safe.
 *
 * @author Siddhant Patni
 */
public class TopKFrequentSearchKeywords {

    private final Map<String, Integer> searchCounts = new HashMap<>();

    /**
     * Records one search for the supplied keyword.
     *
     * @param keyword searched keyword; null is not accepted
     */
    public synchronized void recordSearch(String keyword) {
        if (keyword == null) {
            throw new IllegalArgumentException("Keyword must not be null");
        }
        searchCounts.merge(keyword, 1, Integer::sum);
    }

    /**
     * Returns up to k most frequently searched keywords.
     *
     * @param k maximum number of keywords to return
     * @return keywords ordered by descending count, then alphabetically
     */
    public List<String> topK(int k) {
        if (k <= 0) {
            return Collections.emptyList();
        }

        return searchCounts.entrySet()
                .stream()
                .sorted(
                        Map.Entry.<String, Integer>comparingByValue()
                                .reversed()
                                .thenComparing(Map.Entry.comparingByKey())
                )
                .limit(k)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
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
