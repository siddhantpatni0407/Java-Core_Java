package com.sid.hackerrank;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * HackerRank: Sparse Arrays.
 * Counts how many times each query string occurs in the input collection.
 *
 * Time Complexity: O(N + Q) expected.
 * Space Complexity: O(N) for the frequency map.
 */
public class SparseArrays {

    public static List<Integer> matchingStrings(List<String> strings, List<String> queries) {
        if (strings == null || queries == null) {
            throw new IllegalArgumentException("Strings and queries must not be null");
        }

        Map<String, Integer> frequencies = new HashMap<>();
        for (String value : strings) {
            frequencies.merge(value, 1, Integer::sum);
        }

        List<Integer> result = new ArrayList<>(queries.size());
        for (String query : queries) {
            result.add(frequencies.getOrDefault(query, 0));
        }
        return result;
    }

    public static void main(String[] args) {
        List<String> strings = java.util.Arrays.asList("aba", "baba", "aba", "xzxb");
        List<String> queries = java.util.Arrays.asList("aba", "xzxb", "ab");
        System.out.println(matchingStrings(strings, queries));
    }
}
